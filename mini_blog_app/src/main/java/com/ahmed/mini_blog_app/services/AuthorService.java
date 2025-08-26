package com.ahmed.mini_blog_app.services;

import com.ahmed.mini_blog_app.Dtos.AuthorDto;
import com.ahmed.mini_blog_app.Dtos.UpdateAuthorEmailDto;
import com.ahmed.mini_blog_app.HandelError.AuthorNotFoundException;
import com.ahmed.mini_blog_app.mapper.AuthorMapper;
import com.ahmed.mini_blog_app.models.Author;
import com.ahmed.mini_blog_app.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {

	private final AuthorRepository authorRepository;

	private final AuthorMapper authorMapper;

	public AuthorService(AuthorRepository authorRepository, AuthorMapper authorMapper) {
		this.authorRepository = authorRepository;
		this.authorMapper = authorMapper;
	}

	public AuthorDto addAuthor(AuthorDto authorDto){
		var author = authorMapper.toAuthor(authorDto);
		var savedAuthor = authorRepository.save(author);

		return AuthorMapper.toAuthorDto(savedAuthor);
	}

	public List<AuthorDto> findAllAuthor(){
		return authorRepository.findAll().stream().map(AuthorMapper::toAuthorDto).collect(Collectors.toList());
	}

	public void deleteAuthor(Integer id){
		authorRepository.deleteById(id);
	}

	public AuthorDto findAuthorById(Integer id){
		var author = authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + id));
		return AuthorMapper.toAuthorDto(author);
	}

	public AuthorDto updateEmail(Integer id, UpdateAuthorEmailDto newEmail){
		var author = authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + id));
		author.setEmail(newEmail.newEmail());
		var updatedAuthor = authorRepository.save(author);
		return AuthorMapper.toAuthorDto(updatedAuthor);
	}
}
