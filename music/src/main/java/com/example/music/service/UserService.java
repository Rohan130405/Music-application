package com.example.music.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.music.entity.Users;
import com.example.music.repo.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register a new user
    public String registerUser(Users user) {
        // Check if the user ID already exists
        Optional<Users> existingUser = userRepository.findByUserid(user.getUserid());
        if (existingUser.isPresent()) {
            return "User ID already taken!";
        }
        
        userRepository.save(user);
        return "User registered successfully!";
    }


    // Authenticate user login
    public boolean loginUser(String userid, String password) {
        Optional<Users> userOptional = userRepository.findByUserid(userid);
        
        // Check if user exists and password matches
        return userOptional.isPresent() && userOptional.get().getPassword().equals(password);
    }

    // Get user details by User ID
    public Optional<Users> getUserById(String userid) {
        return userRepository.findByUserid(userid);
    }
}
