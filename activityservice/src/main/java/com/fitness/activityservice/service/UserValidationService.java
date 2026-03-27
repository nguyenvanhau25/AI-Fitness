package com.fitness.activityservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USER-SERVICE")
public interface UserValidationService {

    // có thể dùng webclient nhưng cần loadbalance
    @GetMapping("/api/users/{userId}/validate")
    boolean validateUser(@PathVariable("userId") String userId);
}
