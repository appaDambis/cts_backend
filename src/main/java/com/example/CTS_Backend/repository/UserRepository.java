package com.example.CTS_Backend.repository;

import com.example.CTS_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.nio.file.LinkOption;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}
