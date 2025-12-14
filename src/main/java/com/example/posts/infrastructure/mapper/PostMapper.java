package com.example.posts.infrastructure.mapper;

import com.example.posts.domain.entity.Post;
import com.example.posts.domain.valueobject.PostId;
import com.example.posts.infrastructure.persistence.entity.PostJpaEntity;

/** Mapper mantiene separados dominio (puro) y JPA (infraestructura). */
public final class PostMapper {
    private PostMapper() {
    }

    public static PostJpaEntity toEntity(Post post) {
        PostJpaEntity entity = new PostJpaEntity();
        entity.id = post.getId().getValue();
        entity.title = post.getTitle();
        entity.content = post.getContent();
        entity.createdAt = post.getCreatedAt();
        return entity;
    }

    public static Post toDomain(PostJpaEntity entity) {
        return Post.create(
                PostId.from(entity.id),
                entity.title,
                entity.content,
                entity.createdAt
        );
    }
}
