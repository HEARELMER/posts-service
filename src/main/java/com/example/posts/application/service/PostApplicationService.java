package com.example.posts.application.service;

import com.example.posts.application.command.CreatePostCommand;
import com.example.posts.application.query.GetPostByIdQuery;
import com.example.posts.application.usecase.CreatePostUseCase;
import com.example.posts.application.usecase.GetAllPostsUseCase;
import com.example.posts.application.usecase.GetPostByIdUseCase;
import com.example.posts.domain.entity.Post;
import com.example.posts.domain.exception.PostNotFoundException;
import com.example.posts.domain.port.PostRepository;
import com.example.posts.domain.valueobject.PostId;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Instant;
import java.util.List;

/**
 * Servicio de aplicación: orquesta casos de uso y depende de puertos del dominio.
 * Onion: se inyecta el PostRepository (adaptador de infraestructura) por interfaz.
 */
@ApplicationScoped
public class PostApplicationService implements
        CreatePostUseCase, GetAllPostsUseCase, GetPostByIdUseCase {

    private final PostRepository postRepository;

    public PostApplicationService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Override
    public Post create(CreatePostCommand command) {
        Post post = Post.create(PostId.newId(), command.title(), command.content(), Instant.now());
        return postRepository.save(post);
    }

    @Override
    public List<Post> getAll() {
        return postRepository.findAll();
    }

    @Override
    public Post getById(GetPostByIdQuery query) {
        PostId id = PostId.fromString(query.id());
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(query.id()));
    }
}
