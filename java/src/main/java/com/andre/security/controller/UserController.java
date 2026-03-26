package com.andre.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.andre.security.model.UserEntity;
import com.andre.security.repository.UserRepository;
import com.andre.security.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    @GetMapping("/")
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("hello, anyone can access this endpoint!"); // this will return the signup.html template
    }

    @GetMapping("/home")
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("If you are seeing this, you managed to login!"); // this will return the home.html template
    }
    
    @GetMapping("/admin")
    public ResponseEntity<String> admin() {
        return ResponseEntity.ok("If you are seeing this, you have the ADMIN role!"); // this will return the admin.html template
    }

    // @PostMapping("/login")
    // public ResponseEntity<String> login(UserEntity user) {
    //     // Handle login logic here
    //     userService.login(user);
    //     return ResponseEntity.ok("Login successful! c:");
    // }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(UserEntity user) {
        userService.signup(user); // call the user service to handle the signup logic (e.g., save the user to the database)
        return ResponseEntity.ok("Signed up successfully! :D"); // after successful signup, redirect to the login page
    }

    @GetMapping("/allUsers")
    public ResponseEntity<Iterable<UserEntity>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }


}
