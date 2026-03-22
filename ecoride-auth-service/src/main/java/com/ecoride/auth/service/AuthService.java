package com.ecoride.auth.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecoride.auth.entity.UserAuth;
import com.ecoride.auth.repository.AuthRepository;
import com.ecoride.auth.security.JwtUtil;
import com.ecoride.auth.feign.UserClient;
import com.ecoride.auth.dto.UserDTO;
import com.ecoride.auth.exception.InvalidCredentialsException;

@Service
public class AuthService {

    private final AuthRepository repo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder;
    private final UserClient userClient;

    public AuthService(AuthRepository repo, JwtUtil jwtUtil,
                       BCryptPasswordEncoder encoder,
                       UserClient userClient) {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
        this.encoder = encoder;
        this.userClient = userClient;
    }

    //Register
    public String register(UserAuth user) {

        //Encrypt password
        user.setPassword(encoder.encode(user.getPassword()));

        //Save in Auth DB
        repo.save(user);

        //Call User Service
        UserDTO dto = new UserDTO(user.getName(), user.getEmail());
        userClient.createUser(dto);

        return "User registered successfully";
    }

    //Login
    public String login(String email, String password) {

        UserAuth user = repo.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        return jwtUtil.generateToken(user.getEmail(), user.getRole());
    }
}