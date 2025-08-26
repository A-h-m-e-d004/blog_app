package com.ahmed.mini_blog_app.Dtos;

import java.time.LocalDateTime;

public record PostsResponseDto(

		String title,

		String content,

		LocalDateTime createdAt
) {
}
