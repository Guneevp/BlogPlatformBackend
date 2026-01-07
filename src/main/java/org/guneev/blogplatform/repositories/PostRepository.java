package org.guneev.blogplatform.repositories;

import org.guneev.blogplatform.domain.PostStatus;
import org.guneev.blogplatform.domain.entities.Category;
import org.guneev.blogplatform.domain.entities.Post;
import org.guneev.blogplatform.domain.entities.Tag;
import org.guneev.blogplatform.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {

    List<Post> findAllByStatusAndCategoryAndTagsContaining(PostStatus status, Category category, Tag tag);
    List<Post> findAllByStatusAndCategory(PostStatus status, Category category);
    List<Post> findAllByStatusAndTagsContaining(PostStatus status, Tag tag);
    List<Post> findAllByStatus(PostStatus status);
    List<Post> findAllByAuthorAndStatus(User user, PostStatus status);
}
