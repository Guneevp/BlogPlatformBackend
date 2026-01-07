package org.guneev.blogplatform.services;


import org.guneev.blogplatform.domain.CreatePostRequest;
import org.guneev.blogplatform.domain.UpdatePostRequest;
import org.guneev.blogplatform.domain.entities.Post;
import org.guneev.blogplatform.domain.entities.User;

import java.util.List;
import java.util.UUID;

public interface PostService {

    Post getPost(UUID id);
    List<Post> getAllPosts(UUID categoryId, UUID tagId);
    List<Post> getDraftPosts(User user);
    Post createPost(User user, CreatePostRequest createPostRequest);
    Post updatePost(UUID id, UpdatePostRequest updatePostRequest);
    void deletePost(UUID id);
}
