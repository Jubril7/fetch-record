package com.example.fetchrecord.controller;

import com.example.fetchrecord.model.Post;
import com.example.fetchrecord.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping("/batch-insert")
    public ResponseEntity<String> batchInsert(@RequestParam int count) {
        postService.fetchAndSavePosts(count);
        return ResponseEntity.ok("Started fetching " + count + " posts");
    }

    @GetMapping("/fetch-record")
    public Page<Post> fetchRecord(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "5") int size) {
        return postService.getAllPosts(PageRequest.of(page, size));
    }
}
