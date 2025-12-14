package com.example.posts.application.usecase;

import com.example.posts.application.command.CreatePostCommand;
import com.example.posts.domain.entity.Post;

public interface CreatePostUseCase {
    Post create(CreatePostCommand command);
}
