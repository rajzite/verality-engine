package com.rajzite.social.verality_engine.controller;

import com.rajzite.social.verality_engine.entity.Comment;
import com.rajzite.social.verality_engine.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class CommentController {

    private final CommentService commentService;

    // ✅ CREATE COMMENT (USER or BOT)
    @PostMapping("/{postId}/comments")
    public Comment addComment(
            @PathVariable Long postId,
            @RequestBody Comment comment) {

        return commentService.addComment(comment, postId);
    }

    // ✅ GET ALL COMMENTS (FIX FOR YOUR 405 ERROR)
    @GetMapping("/{postId}/comments")
    public List<Comment> getComments(@PathVariable Long postId) {
        return commentService.getCommentsByPostId(postId);
    }

    // ✅ OPTIONAL: FILTER BY AUTHOR TYPE (USER / BOT)
    @GetMapping("/{postId}/comments/filter")
    public List<Comment> getCommentsByType(
            @PathVariable Long postId,
            @RequestParam String authorType) {

        return commentService.getCommentsByAuthorType(postId, authorType);
    }
}