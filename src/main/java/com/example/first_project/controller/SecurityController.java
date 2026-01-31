package com.example.first_project.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.first_project.model.Users;
import com.example.first_project.repository.UserRepository;

@Controller
public class SecurityController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SecurityController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login";  // your login.html
    }

    @GetMapping("/signUp")
    public String registerForm() {
        return "signUp";  // your signUp.html
    }

    @PostMapping("/signUp")
    public String registerUser(@RequestParam String username,
                               @RequestParam String password,
                            @RequestParam String email) {

        // Create a new user with default role USER
        Users user = new Users();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");

        // Save to MySQL
        userRepository.save(user);

        // Redirect to login page after registration
        return "redirect:/login";
    }

    @GetMapping("/admin")
    public String admin(){
        return "admin/admin";
    }
    
}
