package com.example.posts.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

/** Value Object de identidad; Onion: inmutable y sin dependencias externas. */
public final class PostId {
    private final UUID value;

    private PostId(UUID value) {
        this.value = Objects.requireNonNull(value, "id value is required");
    }

    public static PostId newId() {
        return new PostId(UUID.randomUUID());
    }

    public static PostId from(UUID value) {
        return new PostId(value);
    }

    public static PostId fromString(String value) {
        return new PostId(UUID.fromString(value));
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PostId)) return false;
        PostId postId = (PostId) o;
        return value.equals(postId.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
