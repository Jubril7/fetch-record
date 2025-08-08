package com.example.fetchrecord.service.serviceImpl;

import com.example.fetchrecord.dto.PostDto;
import com.example.fetchrecord.model.Post;
import com.example.fetchrecord.repository.PostRepository;
import com.example.fetchrecord.service.PostService;
import io.netty.resolver.DefaultAddressResolverGroup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
//    private final RestTemplate restTemplate = new RestTemplate();
//    private final WebClient webClient = WebClient.create("https://jsonplaceholder.typicode.com");

    WebClient webClient = WebClient.builder()
            .clientConnector(new ReactorClientHttpConnector(
                    HttpClient.create()
                            .resolver(DefaultAddressResolverGroup.INSTANCE)
            ))
            .baseUrl("https://jsonplaceholder.typicode.com")
            .build();

    @Override
    public CompletableFuture<Void> fetchAndSavePosts(int count) {
        log.info("🔄 Started fetching {} posts (WebClient - async)...", count);

        return webClient.get()
                .uri("/posts")
                .retrieve()
                .bodyToFlux(PostDto.class) // Stream results as they come
                .take(count)               // Only take the requested number
                .collectList()             // Gather them into a list
                .doOnNext(postDtos -> {
                    List<Post> posts = postDtos.stream()
                            .map(this::convertToEntity)
                            .collect(Collectors.toList());

                    log.info("Saving {} posts to DB...", posts.size());
                    postRepository.saveAll(posts);
                })
                .doOnError(error -> log.error("Error fetching or saving posts: {}", error.getMessage(), error))
                .then()
                .toFuture(); // Convert Mono<Void> to CompletableFuture<Void>
    }

    private Post convertToEntity(PostDto dto) {
        Post post = new Post();
        post.setId(dto.getId());
        post.setTitle(dto.getTitle());
        post.setBody(dto.getBody());
        post.setUserId(dto.getUserId());
        post.setReactions(0);
        return post;
    }


    @Override
    public Page<Post> getAllPosts(Pageable pageable) {
        return postRepository.findAll(pageable);
    }
}
