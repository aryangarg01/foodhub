package com.foodhub.auth.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest (

	@NotBlank(message="Name is required")
	String name,
	
	@NotBlank(message="Password is required")
	@Size(min=8, message="Password must be at least 8 characters long")
	String password,
	
	@NotBlank(message="Email is required")
	String email
) {}
