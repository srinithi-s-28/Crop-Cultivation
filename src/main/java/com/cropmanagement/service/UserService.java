package com.cropmanagement.service;

import com.cropmanagement.model.User;
import com.cropmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @PostConstruct
    public void initDefaultUsers() {
        // Initialize with default users if they don't exist
        if (!userExists("admin")) {
            User admin = new User("admin", "admin123", "System Admin", "admin@crop.com", "ADMIN");
            registerUser(admin);
        }
        if (!userExists("farmer")) {
            User farmer = new User("farmer", "farmer123", "Demo Farmer", "farmer@crop.com", "FARMER");
            registerUser(farmer);
        }
    }
    
    public boolean registerUser(User user) {
        if (userExists(user.getUsername())) {
            return false; // Username already exists
        }
        userRepository.save(user);
        return true;
    }
    
    public User authenticateUser(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
    
    public boolean userExists(String username) {
        return userRepository.findByUsername(username) != null;
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}