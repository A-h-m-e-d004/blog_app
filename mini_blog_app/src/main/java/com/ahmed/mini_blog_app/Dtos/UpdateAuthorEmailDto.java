package com.ahmed.mini_blog_app.Dtos;

import jakarta.validation.constraints.NotEmpty;

public record UpdateAuthorEmailDto(

		@NotEmpty(message = "The email should not be empty")
		String newEmail
) {
}
