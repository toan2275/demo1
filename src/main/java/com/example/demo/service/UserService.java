package com.example.demo.service;

import com.example.demo.request.*;
import com.example.demo.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse create(CreateUserRequest req);

    UserResponse update(Long id, UpdateUserRequest req);

    void delete(Long id);

    List<UserResponse> getAll();

    UserResponse getById(Long id);

    List<UserResponse> search(String keyword);
}