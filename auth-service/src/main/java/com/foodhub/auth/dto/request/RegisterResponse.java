package com.foodhub.auth.dto.request;

public record RegisterResponse(
	
	Long id,
	String name,
	String email, 
	String message
	
) {}
