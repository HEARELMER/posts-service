package com.example.posts.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "posts")
public class PostJpaEntity {
    @Id
    public UUID id;

    @Column(nullable = false)
    public String title;

    @Column(nullable = false, length = 4000)
    public String content;

    @Column(nullable = false)
    public Instant createdAt;
}
