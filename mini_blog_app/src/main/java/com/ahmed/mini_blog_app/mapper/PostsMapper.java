package com.ahmed.mini_blog_app.mapper;

import com.ahmed.mini_blog_app.Dtos.PostsDto;
import com.ahmed.mini_blog_app.Dtos.PostsResponseDto;
import com.ahmed.mini_blog_app.models.Author;
import com.ahmed.mini_blog_app.models.Posts;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PostsMapper {

	public Posts toPosts(PostsDto postsDto){
		Posts posts = new Posts();
		posts.setTitle(postsDto.title());
		posts.setContent(postsDto.content());
		posts.setCreatedAt(LocalDateTime.now());

		Author author = new Author();
		author.setId(postsDto.author_id());

		posts.setAuthor(author);

		return posts;
	}

	public static PostsResponseDto toPostsResponseDto(Posts posts){
		return new PostsResponseDto(posts.getTitle(), posts.getContent(), posts.getCreatedAt());
	}
}
