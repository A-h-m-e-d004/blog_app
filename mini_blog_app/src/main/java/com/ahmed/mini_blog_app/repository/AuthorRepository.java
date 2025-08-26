package com.ahmed.mini_blog_app.repository;

import com.ahmed.mini_blog_app.models.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Integer> {
}
