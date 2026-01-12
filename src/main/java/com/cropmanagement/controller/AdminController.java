package com.cropmanagement.controller;

import com.cropmanagement.model.*;
import com.cropmanagement.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.Map;

@Controller
public class AdminController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private FieldService fieldService;
    
    @Autowired
    private CropScheduleService cropScheduleService;

    @GetMapping("/admin/users")
    public String viewUsers(HttpSession session, Model model) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("username", session.getAttribute("user"));
        return "admin/users";
    }

    @PostMapping("/users/add")
    public String addUser(@RequestParam String username, @RequestParam String password,
                         @RequestParam String fullName, @RequestParam String email,
                         @RequestParam String role, HttpSession session) {

        User user = new User(username, password, fullName, email, role);
        boolean success = userService.registerUser(user);

        if (success) {
            return "redirect:/admin/users";
        } else {
            // Username already exists, redirect back with error
            return "redirect:/admin-dashboard?error=username_exists";
        }
    }

    @PostMapping("/api/users/add")
    public ResponseEntity<?> addUserApi(@RequestParam String username, @RequestParam String password,
                                       @RequestParam String fullName, @RequestParam String email,
                                       @RequestParam String role, HttpSession session) {

        // Check if user is admin
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("success", false, "message", "Access denied"));
        }

        User user = new User(username, password, fullName, email, role);
        boolean success = userService.registerUser(user);

        if (success) {
            return ResponseEntity.ok(Map.of("success", true, "message", "User added successfully"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Username already exists"));
        }
    }

    @GetMapping("/system-stats")
    public String viewSystemStats(HttpSession session, Model model) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }
        
        model.addAttribute("totalUsers", userService.getAllUsers().size());
        model.addAttribute("totalFields", fieldService.getAllFields().size());
        model.addAttribute("totalSchedules", cropScheduleService.getAllSchedules().size());
        model.addAttribute("username", session.getAttribute("user"));
        return "admin/system-stats";
    }

    @GetMapping("/all-fields")
    public String viewAllFields(HttpSession session, Model model) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }
        
        model.addAttribute("fields", fieldService.getAllFields());
        model.addAttribute("username", session.getAttribute("user"));
        return "admin/all-fields";
    }

    @GetMapping("/all-schedules")
    public String viewAllSchedules(HttpSession session, Model model) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }
        
        model.addAttribute("schedules", cropScheduleService.getAllSchedules());
        model.addAttribute("username", session.getAttribute("user"));
        return "admin/all-schedules";
    }
}