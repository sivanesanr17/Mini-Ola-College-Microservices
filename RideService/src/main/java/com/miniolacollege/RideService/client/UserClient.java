package com.miniolacollege.RideService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.miniolacollege.RideService.dto.User;

@FeignClient(name = "USER-SERVICE")  
public interface UserClient {

    @GetMapping("/users/{userId}")
    User getUserById(@PathVariable Long userId);
}
