package com.fitness.userservice.map;

import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import org.springframework.context.annotation.Bean;


public class UserMapping {
    // chuyển từ user -> userresponse
    public static UserResponse convertToResponse(User user){
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setRole(user.getRole().toString());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setAddress(user.getAddress());
        userResponse.setPhone(user.getPhone());
        userResponse.setLastName(user.getLastName());
        userResponse.setCreatedAt(user.getCreatedAt());
        return userResponse;
    }

}
