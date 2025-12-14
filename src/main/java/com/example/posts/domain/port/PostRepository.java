package com.example.posts.domain.port;

import com.example.posts.domain.entity.Post;
import com.example.posts.domain.valueobject.PostId;

import java.util.List;
import java.util.Optional;

/** Puerto de persistencia; implementado en infraestructura. */
public interface PostRepository {
    Post save(Post post);
    List<Post> findAll();
    Optional<Post> findById(PostId id);
}
