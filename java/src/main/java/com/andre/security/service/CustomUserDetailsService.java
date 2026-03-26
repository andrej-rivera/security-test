package com.andre.security.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.andre.security.model.UserEntity;
import com.andre.security.repository.UserRepository;

// this service implements UserDetailsService, which is a core interface in Spring Security for loading user-specific data
// it is used by Spring Security to retrieve user details during authentication so we need to implement it ourself to tell Spring Security how to load our custom userEntities from our database
@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Retrieve user from the database
        Optional<UserEntity> userEntity = userRepository.findByUsername(username);
        
        // If user is not found, throw an exception
        if (!userEntity.isPresent()) {
            throw new UsernameNotFoundException("User not found");
        }

        // Build a UserDetails object
        UserEntity user = userEntity.get();
        UserDetails userDetails = User.withUsername(user.getUsername())
            .password(user.getPassword())
            .roles(user.getRoles().split(","))
            .build();

        return userDetails;
    }
}