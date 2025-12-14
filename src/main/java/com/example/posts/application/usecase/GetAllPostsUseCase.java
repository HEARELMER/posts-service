package com.example.posts.application.usecase;

import com.example.posts.domain.entity.Post;

import java.util.List;

public interface GetAllPostsUseCase {
    List<Post> getAll();
}
