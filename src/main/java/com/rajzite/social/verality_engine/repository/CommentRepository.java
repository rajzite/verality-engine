package com.rajzite.social.verality_engine.repository;

import com.rajzite.social.verality_engine.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId);

    List<Comment> findByPostIdAndAuthorType(Long postId, String authorType);
}
