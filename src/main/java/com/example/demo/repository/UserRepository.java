package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // lấy user chưa bị xóa
    List<User> findByDeletedFalse();

    Optional<User> findByIdAndDeletedFalse(Long id);

    // tìm kiếm đơn giản theo username
    List<User> findByUsernameContainingAndDeletedFalse(String keyword);
}