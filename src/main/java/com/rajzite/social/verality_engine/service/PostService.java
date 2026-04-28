package com.rajzite.social.verality_engine.service;


import com.rajzite.social.verality_engine.entity.Post;
import com.rajzite.social.verality_engine.entity.enums.InteractionType;
import com.rajzite.social.verality_engine.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final RedisGuardService redisGuardService;

    public Post createPost(Post post) {
        post.setCreatedAt(LocalDateTime.now());
        return postRepository.save(post);
    }

    public void likePost(Long postId) {
        redisGuardService.updateVirality(postId, InteractionType.LIKE);
    }
}
