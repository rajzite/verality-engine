package com.rajzite.social.verality_engine.entity;


import com.rajzite.social.verality_engine.entity.enums.AuthorType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long postId;

    private Long authorId;

    @Enumerated(EnumType.STRING)
    private AuthorType authorType;

    private String content;

    private int depthLevel;

    private LocalDateTime createdAt;
}
