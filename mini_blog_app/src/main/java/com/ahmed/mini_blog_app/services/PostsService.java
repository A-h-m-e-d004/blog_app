package com.ahmed.mini_blog_app.services;


import com.ahmed.mini_blog_app.Dtos.PostsDto;
import com.ahmed.mini_blog_app.Dtos.PostsResponseDto;
import com.ahmed.mini_blog_app.mapper.PostsMapper;
import com.ahmed.mini_blog_app.repository.PostsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostsService {

	private final PostsRepository postsRepository;

	private final PostsMapper postsMapper;

	public PostsService(PostsRepository postsRepository, PostsMapper postsMapper) {
		this.postsRepository = postsRepository;
		this.postsMapper = postsMapper;
	}

	public PostsResponseDto addPost(PostsDto postsDto){
		var post = postsMapper.toPosts(postsDto);
		var saved = postsRepository.save(post);
		return PostsMapper.toPostsResponseDto(saved);
	}

	public List<PostsResponseDto> findAllPosts(){
		return postsRepository.findAll().stream().map(PostsMapper::toPostsResponseDto).collect(Collectors.toList());
	}

	public List<PostsResponseDto> findPostsByAuthorId(Integer id){
		return postsRepository.findPostsByAuthorId(id).stream().map(PostsMapper::toPostsResponseDto).collect(Collectors.toList());
	}

	public void deletePostById(Integer id){
		postsRepository.deleteById(id);
	}
}
