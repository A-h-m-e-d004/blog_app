package com.ahmed.mini_blog_app.Dtos;

import com.ahmed.mini_blog_app.models.Author;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record PostsDto(

		@NotEmpty(message = "The title should be not empty")
		String title,

		@NotEmpty(message = "The content should be not empty")
		String content,

		@NotNull(message = "The author should be not empty")
		Integer author_id
) {
}
