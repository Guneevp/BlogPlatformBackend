package org.guneev.blogplatform.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.guneev.blogplatform.domain.CreatePostRequest;
import org.guneev.blogplatform.domain.UpdatePostRequest;
import org.guneev.blogplatform.domain.dtos.CreatePostRequestDto;
import org.guneev.blogplatform.domain.dtos.PostDto;
import org.guneev.blogplatform.domain.dtos.UpdatePostRequestDto;
import org.guneev.blogplatform.domain.entities.Post;
import org.guneev.blogplatform.domain.entities.User;
import org.guneev.blogplatform.mappers.PostMapper;
import org.guneev.blogplatform.services.PostService;
import org.guneev.blogplatform.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final PostMapper postMapper;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<PostDto>>  getAllPosts(@RequestParam(required = false) UUID categoryId,
                                                      @RequestParam(required = false) UUID tagId) {
        List<Post> posts = postService.getAllPosts(categoryId, tagId);
        List<PostDto> postDtos = posts.stream().map(postMapper::toDto).toList();
        return ResponseEntity.ok(postDtos);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<PostDto> getPost(@PathVariable UUID id) {
        Post post = postService.getPost(id);
        PostDto postDto = postMapper.toDto(post);
        return ResponseEntity.ok(postDto);
    }

    @GetMapping(path = "/drafts")
    public ResponseEntity<List<PostDto>> getDrafts(@RequestAttribute UUID userId) {
        User loggedInUser = userService.getUserById(userId);
        List<Post> draftPosts =  postService.getDraftPosts(loggedInUser);
        List<PostDto> postDtos = draftPosts.stream().map(postMapper::toDto).toList();
        return new  ResponseEntity<>(postDtos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PostDto> createPost(
            @RequestBody CreatePostRequestDto createPostRequestDto,
            @RequestAttribute UUID userId) {
        User loggedInUser = userService.getUserById(userId);
        CreatePostRequest createPostRequest = postMapper.toCreatePostRequest(createPostRequestDto);
        Post createdPost =  postService.createPost(loggedInUser, createPostRequest);
        PostDto createdPostDto = postMapper.toDto(createdPost);
        return new ResponseEntity<>(createdPostDto, HttpStatus.CREATED);
    }


    @PutMapping(path = "/{id}")
    public ResponseEntity<PostDto> updatePost(
            @Valid @RequestBody UpdatePostRequestDto updatePostRequestDto,
            @PathVariable UUID id) {
        UpdatePostRequest updatePostRequest = postMapper.toUpdatePostRequest(updatePostRequestDto);
        Post updatedPost = postService.updatePost(id, updatePostRequest);
        PostDto updatedPostDto = postMapper.toDto(updatedPost);
        return new ResponseEntity<>(updatedPostDto, HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<PostDto> deletePost(@PathVariable UUID id) {
        postService.deletePost(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
