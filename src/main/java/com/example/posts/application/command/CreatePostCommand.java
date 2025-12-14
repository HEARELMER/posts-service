package com.example.posts.application.command;

/** Comando de entrada para crear un Post. */
public record CreatePostCommand(String title, String content) { }
