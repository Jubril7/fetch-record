package com.example.fetchrecord.repository;

import com.example.fetchrecord.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

}
