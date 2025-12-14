package com.example.posts.infrastructure.persistence;

import com.example.posts.domain.entity.Post;
import com.example.posts.domain.port.PostRepository;
import com.example.posts.domain.valueobject.PostId;
import com.example.posts.infrastructure.mapper.PostMapper;
import com.example.posts.infrastructure.persistence.entity.PostJpaEntity;
import com.example.posts.infrastructure.persistence.repository.PostJpaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de infraestructura que implementa el puerto de dominio.
 * Onion: depende del dominio, no al revés.
 */
@ApplicationScoped
public class PostRepositoryPanache implements PostRepository {

    private final PostJpaRepository jpaRepository;

    public PostRepositoryPanache(PostJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional
    public Post save(Post post) {
        PostJpaEntity entity = PostMapper.toEntity(post);
        jpaRepository.persist(entity);
        jpaRepository.flush();
        return PostMapper.toDomain(entity);
    }

    @Override
    public List<Post> findAll() {
        return jpaRepository.listAll()
                .stream()
                .map(PostMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Post> findById(PostId id) {
        return jpaRepository.findByIdOptional(id.getValue())
                .map(PostMapper::toDomain);
    }
}
