package com.foodhub.auth.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.foodhub.auth.entity.Role;
import com.foodhub.auth.enums.RoleName;
import com.foodhub.auth.repository.RoleRepository;

@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner initializeRoles(RoleRepository roleRepo) {
		return args -> {
			for(RoleName roleName: RoleName.values()) {
				if(roleRepo.findByRole(roleName).isEmpty()) {
					
					Role role = new Role();
					role.setId((long) roleName.ordinal() + 1);
					role.setRole(roleName);
					roleRepo.save(role);	
				}
			}
		};
	}
}
