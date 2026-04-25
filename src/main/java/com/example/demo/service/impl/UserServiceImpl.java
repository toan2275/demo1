package com.example.demo.service.impl;

import com.example.demo.request.*;
import com.example.demo.response.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse create(CreateUserRequest req) {

        User user = UserMapper.toEntity(req);
        userRepository.save(user);

        return UserMapper.toResponse(user);
    }

    @Override
    public UserResponse update(Long id, UpdateUserRequest req) {

        User user = userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserMapper.update(user, req);

        return UserMapper.toResponse(userRepository.save(user));
    }



    @Override
    public void delete(Long id) {

        User user = userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setDeleted(true);

        userRepository.save(user);
    }

    @Override
    public UserResponse getById(Long id) {
        User user = userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return UserMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAll() {

        return userRepository.findByDeletedFalse()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    @Override
    public List<UserResponse> search(String keyword) {

        return userRepository
                .findByUsernameContainingAndDeletedFalse(keyword)
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }
}
