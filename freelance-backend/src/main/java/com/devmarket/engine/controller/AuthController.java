package com.devmarket.engine.controller;

import com.devmarket.engine.entity.User;
import com.devmarket.engine.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
// Frontend port 3001-la run aagaradhala idha kandippa add pannanum
@CrossOrigin(origins = "http://localhost:3001") 
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            // User-ah save panna service-ah call panrom
            User registeredUser = userService.registerUser(user);
            return ResponseEntity.ok("User registered successfully with ID: " + registeredUser.getId());
        } catch (Exception e) {
            // Yedhavadhu error vandha (e.g. Duplicate Email) idha anupuvom
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        // Login logic inga varum
        return ResponseEntity.ok("Login logic to be implemented");
    }
}
