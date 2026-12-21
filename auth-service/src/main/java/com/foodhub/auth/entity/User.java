package com.foodhub.auth.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false, length=100)
	private String name;
	
	@Column(nullable=false, length=255, unique=true)
	private String email;
	
	@Column(nullable=false, name="password_hash")
	private String passwordHash;
	
	@Column(nullable=false)
	private boolean enabled;
	
	@Column(nullable=false, name="created_at")
	private LocalDateTime createdAt;
	
	@Column(nullable=false, name="updated_at")
	private LocalDateTime updatedAt;
	
	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}
	
	@PreUpdate
	public void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
	
	@ManyToMany(fetch=FetchType.LAZY)
	@JoinTable(
		name = "user_roles",	
		joinColumns = @JoinColumn(name = "user_id"),
		inverseJoinColumns = @JoinColumn(name = "role_id"))
	private Set<Role> roles = new HashSet<>(); 

}
