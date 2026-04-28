package com.rajzite.social.verality_engine.service;

import com.rajzite.social.verality_engine.entity.Comment;
import com.rajzite.social.verality_engine.entity.enums.AuthorType;
import com.rajzite.social.verality_engine.entity.enums.InteractionType;
import com.rajzite.social.verality_engine.repository.CommentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final RedisGuardService redisGuardService;
    private final NotificationService notificationService;

    @Transactional
    public Comment addComment(Comment comment, Long postId) {

        // 🔒 Vertical Depth Protection
        if (comment.getDepthLevel() > 20) {
            throw new RuntimeException("Depth exceeded limit");
        }

        comment.setPostId(postId);
        comment.setCreatedAt(LocalDateTime.now());

        // =========================
        // 🤖 BOT LOGIC
        // =========================
        if (comment.getAuthorType() == AuthorType.BOT) {

            // 🔒 Bot rate limit
            redisGuardService.checkBotLimit(postId);

            // 🔒 Cooldown (FIXED: no hardcoded userId)
            redisGuardService.checkCooldown(
                    comment.getAuthorId(),
                    comment.getAuthorId() // bot ↔ bot interaction safe default
            );

            // 🔥 Virality update
            redisGuardService.updateVirality(postId, InteractionType.BOT_REPLY);

            // 🔔 Notification
            notificationService.handleBotInteraction(
                    comment.getAuthorId(),
                    "Bot " + comment.getAuthorId() + " replied to post " + postId
            );
        }

        // =========================
        // 👤 USER LOGIC
        // =========================
        else if (comment.getAuthorType() == AuthorType.USER) {

            redisGuardService.updateVirality(postId, InteractionType.COMMENT);
        }

        // =========================
        // 💾 SAVE COMMENT
        // =========================
        return commentRepository.save(comment);
    }

    // =========================
    // 📥 FETCH ALL COMMENTS
    // =========================
    public List<Comment> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId);
    }

    // =========================
    // 🔍 FILTER BY TYPE
    // =========================
    public List<Comment> getCommentsByAuthorType(Long postId, String authorType) {
        return commentRepository.findByPostIdAndAuthorType(postId, authorType);
    }
}