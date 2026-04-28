package com.rajzite.social.verality_engine.repository;

import com.rajzite.social.verality_engine.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
