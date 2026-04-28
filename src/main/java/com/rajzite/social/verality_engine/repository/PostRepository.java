package com.rajzite.social.verality_engine.repository;

import com.rajzite.social.verality_engine.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
