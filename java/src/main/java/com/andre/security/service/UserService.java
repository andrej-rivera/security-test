package com.andre.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.andre.security.model.UserEntity;
import com.andre.security.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
 
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserEntity signup(UserEntity user) {
        // you can add additional logic here, such as checking if the username already exists, validating the password strength, etc.
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        UserEntity u = new UserEntity();
        u.setUsername(user.getUsername());
        u.setPassword(passwordEncoder.encode(user.getPassword()));
        u.setRoles(user.getRoles());

        return userRepository.save(u);
    }


}
