package com.example.demo.mapper;

import com.example.demo.request.CreateUserRequest;
import com.example.demo.request.UpdateUserRequest;
import com.example.demo.response.UserResponse;
import com.example.demo.entity.User;

public class UserMapper {

    public static User toEntity(CreateUserRequest req) {
        return User.builder()
                .username(req.getUsername())
                .password(req.getPassword())
                .email(req.getEmail())
                .deleted(false)
                .build();
    }

    public static UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .build();
    }

    public static void update(User user, UpdateUserRequest req) {
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
    }
}
