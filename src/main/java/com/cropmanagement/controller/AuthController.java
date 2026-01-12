package com.cropmanagement.controller;

import com.cropmanagement.model.User;
import com.cropmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/")
    public String home() {
        return "login-selection";
    }
    
    @GetMapping("/login")
    public String loginPage() {
        return "redirect:/";
    }
    
    @GetMapping("/admin-login")
    public String adminLoginPage() {
        return "admin-login";
    }
    
    @GetMapping("/farmer-login")
    public String farmerLoginPage() {
        return "farmer-login";
    }
    
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
    
    @PostMapping("/admin-login")
    public String adminLogin(@RequestParam String username, @RequestParam String password, 
                            HttpSession session, Model model) {
        
        User user = userService.authenticateUser(username, password);
        if (user != null && "ADMIN".equals(user.getRole())) {
            session.setAttribute("user", user.getUsername());
            session.setAttribute("fullName", user.getFullName());
            session.setAttribute("role", user.getRole());
            return "redirect:/admin-dashboard";
        } else {
            model.addAttribute("error", "Invalid admin credentials");
            return "admin-login";
        }
    }
    
    @PostMapping("/farmer-login")
    public String farmerLogin(@RequestParam String username, @RequestParam String password, 
                             HttpSession session, Model model) {
        
        User user = userService.authenticateUser(username, password);
        if (user != null && "FARMER".equals(user.getRole())) {
            session.setAttribute("user", user.getUsername());
            session.setAttribute("fullName", user.getFullName());
            session.setAttribute("role", user.getRole());
            return "redirect:/farmer-dashboard";
        } else {
            model.addAttribute("error", "Invalid farmer credentials");
            return "farmer-login";
        }
    }
    
    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password,
                          @RequestParam String fullName, @RequestParam String email,
                          @RequestParam String role, @RequestParam(required = false) String phone,
                          @RequestParam(required = false) String address, Model model) {
        
        if (userService.userExists(username)) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }
        
        User user = new User(username, password, fullName, email, role);
        user.setPhone(phone);
        user.setAddress(address);
        
        if (userService.registerUser(user)) {
            model.addAttribute("success", "Registration successful! Please login.");
            return "login";
        } else {
            model.addAttribute("error", "Registration failed");
            return "register";
        }
    }
    
    @GetMapping("/admin-dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }
        model.addAttribute("username", session.getAttribute("user"));
        model.addAttribute("fullName", session.getAttribute("fullName"));
        return "admin-dashboard";
    }
    
    @GetMapping("/farmer-dashboard")
    public String farmerDashboard(HttpSession session, Model model) {
        if (!"FARMER".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        
        String username = (String) session.getAttribute("user");
        
        model.addAttribute("username", username);
        model.addAttribute("fullName", session.getAttribute("fullName"));
        
        return "farmer-dashboard";
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}