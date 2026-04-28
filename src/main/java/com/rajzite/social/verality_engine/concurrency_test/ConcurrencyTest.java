package com.rajzite.social.verality_engine.concurrency_test;

import com.rajzite.social.verality_engine.entity.Comment;
import com.rajzite.social.verality_engine.entity.enums.AuthorType;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ConcurrencyTest {

    public static void main(String[] args) throws Exception {

        int threads = 200;
        ExecutorService executor = Executors.newFixedThreadPool(50);

        for (int i = 0; i < threads; i++) {

            executor.submit(() -> {
                try {
                    RestTemplate restTemplate = new RestTemplate();

                    String url = "http://localhost:8080/api/posts/1/comments";

                    Comment comment = new Comment();
                    comment.setAuthorId(1L);
                    comment.setAuthorType(AuthorType.BOT);
                    comment.setContent("Spam bot");
                    comment.setDepthLevel(1);

                    restTemplate.postForObject(url, comment, String.class);

                } catch (Exception ignored) {}
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Test completed");
    }
}
