package com.example.fetchrecord.service;

import com.example.fetchrecord.model.Post;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import java.util.concurrent.CompletableFuture;

public interface PostService {
    CompletableFuture<Void> fetchAndSavePosts(int count);
    Page<Post> getAllPosts(Pageable pageable);
}
