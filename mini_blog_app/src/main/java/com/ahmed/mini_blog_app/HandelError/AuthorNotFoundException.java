package com.ahmed.mini_blog_app.HandelError;

public class AuthorNotFoundException extends RuntimeException{
	public AuthorNotFoundException(String message){
		super(message);
	}
}
