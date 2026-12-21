package com.foodhub.auth.entity;

import com.foodhub.auth.enums.RoleName;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="roles")
@Getter
@Setter
public class Role {

	@Id
	private Long id;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false, unique=true, length=50)
	private RoleName role;
	
}
