package com.ecoride.auth.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.ecoride.auth.dto.UserDTO;

@FeignClient(name = "ecoride-user-service")
public interface UserClient {

    @PostMapping("/users")
    void createUser(@RequestBody UserDTO userDTO);
}