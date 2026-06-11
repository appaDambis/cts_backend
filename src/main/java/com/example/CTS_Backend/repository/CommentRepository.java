package com.example.CTS_Backend.repository;

import com.example.CTS_Backend.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
