package com.example.posts.domain.entity;

import com.example.posts.domain.valueobject.PostId;

import java.time.Instant;
import java.util.Objects;

/**
 * Entidad de dominio pura; Onion: no conoce Quarkus ni JPA, solo value objects.
 */
public class Post {
    private final PostId id;
    private final String title;
    private final String content;
    private final Instant createdAt;

    private Post(PostId id, String title, String content, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.title = validate(title, "title");
        this.content = validate(content, "content");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt is required");
    }

    public static Post create(PostId id, String title, String content, Instant createdAt) {
        return new Post(id, title, content, createdAt);
    }

    private String validate(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Post " + field + " cannot be blank");
        }
        return value.trim();
    }

    public PostId getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
