package com.ahmed.mini_blog_app.Dtos;

import jakarta.validation.constraints.NotEmpty;

public record AuthorDto(

		@NotEmpty(message = "The name should be not empty")
		String name,

		@NotEmpty(message = "The email should be not empty")
		String email
) {
}
