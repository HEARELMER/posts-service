package com.example.posts.application.usecase;

import com.example.posts.application.query.GetPostByIdQuery;
import com.example.posts.domain.entity.Post;

public interface GetPostByIdUseCase {
    Post getById(GetPostByIdQuery query);
}
