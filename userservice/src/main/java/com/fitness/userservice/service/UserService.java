package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.map.UserMapping;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;


    @Transactional
    public @Nullable UserResponse register(@Valid RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email address already in use");
        }
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setAddress(request.getAddress());
        user.setPhone(request.getPhone());
        User saved = userRepository.save(user);
        UserResponse userResponse = UserMapping.convertToResponse(saved);
        return userResponse;
    }

    public @Nullable UserResponse getUser(String id) {
        User user = userRepository.findById(id).orElse(null);
        UserResponse userResponse = UserMapping.convertToResponse(user);
        return userResponse;
    }

    public @Nullable Boolean exitsByUserId(String userId) {
        log.info("user validation api for userId: {}", userId);
        return userRepository.existsById(userId);
    }
}
