package com.andre.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.andre.security.model.UserEntity;
import com.andre.security.repository.UserRepository;

@SpringBootApplication
public class SecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecurityApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (userRepository.findByUsername("admin").isEmpty()) {
				UserEntity user = new UserEntity();	
				user.setUsername("admin");
				user.setPassword(passwordEncoder.encode("password"));
				user.setRoles("ADMIN");
				userRepository.save(user);
			}
		};
	}
}
