package com.ahmed.mini_blog_app.controllers;

import com.ahmed.mini_blog_app.Dtos.AuthorDto;
import com.ahmed.mini_blog_app.Dtos.UpdateAuthorEmailDto;
import com.ahmed.mini_blog_app.services.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AuthorController {

	private final AuthorService authorService;

	public AuthorController(AuthorService authorService) {
		this.authorService = authorService;
	}

	@PostMapping("/author")
	public ResponseEntity<AuthorDto> addAuthor(@Valid @RequestBody AuthorDto authorDto){
		var saved = authorService.addAuthor(authorDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@GetMapping("/getAllAuthors")
	public List<AuthorDto> findAllAuthor(){
		return authorService.findAllAuthor();
	}

	@DeleteMapping("/deleteAuthor/{author_id}")
	public void deleteAuthor(@PathVariable("author_id") Integer id){
		authorService.deleteAuthor(id);
	}

	@PutMapping("/updateAuthor/{author_id}")
	public ResponseEntity<AuthorDto> updateEmail(@PathVariable("author_id") Integer id, @Valid @RequestBody UpdateAuthorEmailDto newEmail){
		var updated = authorService.updateEmail(id, newEmail);
		return ResponseEntity.status(HttpStatus.OK).body(updated);
	}

	@GetMapping("/author/{author_id}")
	public ResponseEntity<AuthorDto> findAuthorById(@PathVariable("author_id") Integer id){
		var author = authorService.findAuthorById(id);
		return ResponseEntity.status(HttpStatus.FOUND).body(author);
	}
}
