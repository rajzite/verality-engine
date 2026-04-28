package com.rajzite.social.verality_engine.controller;

import com.rajzite.social.verality_engine.entity.Post;
import com.rajzite.social.verality_engine.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public Post create(@RequestBody Post post) {
        return postService.createPost(post);
    }

    @PostMapping("/{postId}/like")
    public String like(@PathVariable Long postId) {
        postService.likePost(postId);
        return "Liked";
    }
}
