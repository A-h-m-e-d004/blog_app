package com.ahmed.mini_blog_app.repository;

import com.ahmed.mini_blog_app.models.Posts;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostsRepository extends JpaRepository<Posts, Integer>{

	List<Posts> findPostsByAuthorId(Integer id);
}
