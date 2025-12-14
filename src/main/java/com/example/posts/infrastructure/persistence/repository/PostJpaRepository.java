package com.example.posts.infrastructure.persistence.repository;

import com.example.posts.infrastructure.persistence.entity.PostJpaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

/** Repositorio concreto de infraestructura (Panache). */
@ApplicationScoped
public class PostJpaRepository implements PanacheRepositoryBase<PostJpaEntity, UUID> {
}
