package com.ahmed.mini_blog_app.mapper;

import com.ahmed.mini_blog_app.Dtos.AuthorDto;
import com.ahmed.mini_blog_app.models.Author;
import org.springframework.stereotype.Service;

@Service
public class AuthorMapper {

	public Author toAuthor(AuthorDto authorDto){
		Author author = new Author();
		author.setName(authorDto.name());
		author.setEmail(authorDto.email());
		return author;
	}

	public static AuthorDto toAuthorDto(Author author){
		return new AuthorDto(author.getName(), author.getEmail());
	}
}
