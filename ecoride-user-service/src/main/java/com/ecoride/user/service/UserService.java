package com.ecoride.user.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecoride.user.entity.User;
import com.ecoride.user.repository.UserRepository;
import com.ecoride.user.exception.UserNotFoundException;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //Create user
    public User createUser(User user) {
        return userRepository.save(user);
    }

    //Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    //Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }
}