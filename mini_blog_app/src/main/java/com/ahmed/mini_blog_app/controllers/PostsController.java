package com.ahmed.mini_blog_app.controllers;

import com.ahmed.mini_blog_app.Dtos.PostsDto;
import com.ahmed.mini_blog_app.Dtos.PostsResponseDto;
import com.ahmed.mini_blog_app.services.PostsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostsController {

	private final PostsService postsService;

	public PostsController(PostsService postsService) {
		this.postsService = postsService;
	}

	@PostMapping("/post")
	public ResponseEntity<PostsResponseDto> addPost(@Valid @RequestBody PostsDto postsDto){
		var saved = postsService.addPost(postsDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@GetMapping("/posts")
	public ResponseEntity<List<PostsResponseDto>> findAllPosts(){
		return ResponseEntity.status(HttpStatus.OK).body(postsService.findAllPosts());
	}

	@GetMapping("/posts/{author_id}")
	public ResponseEntity<List<PostsResponseDto>> findPostsByAuthorId(@PathVariable("author_id") Integer id){
		return ResponseEntity.status(HttpStatus.OK).body(postsService.findPostsByAuthorId(id));
	}

	@DeleteMapping("/post/{post_id}")
	public void deletePostById(@PathVariable("post_id") Integer id){
		postsService.deletePostById(id);
	}

}
