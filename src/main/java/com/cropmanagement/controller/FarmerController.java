package com.cropmanagement.controller;

import com.cropmanagement.model.*;
import com.cropmanagement.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;

@Controller
public class FarmerController {

    @Autowired
    private FieldService fieldService;
    
    @Autowired
    private CropScheduleService cropScheduleService;

    @GetMapping("/fields")
    public String viewFields(HttpSession session, Model model) {
        String username = (String) session.getAttribute("user");
        if (username == null || !"FARMER".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        
        model.addAttribute("fields", fieldService.getFieldsByOwner(username));
        model.addAttribute("username", username);
        model.addAttribute("fullName", session.getAttribute("fullName"));
        return "fields";
    }

    @PostMapping("/fields/add")
    public String addField(@RequestParam String fieldName, @RequestParam String location,
                          @RequestParam double areaHectares, @RequestParam String soilType,
                          HttpSession session) {
        String username = (String) session.getAttribute("user");
        
        Field field = new Field(null, fieldName, location, areaHectares, soilType, username);
        fieldService.saveField(field);
        
        return "redirect:/fields";
    }
    
    @GetMapping("/crops")
    public String viewCrops(HttpSession session, Model model) {
        String username = (String) session.getAttribute("user");
        if (username == null || !"FARMER".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        
        model.addAttribute("schedules", cropScheduleService.getSchedulesByOwner(username));
        model.addAttribute("fields", fieldService.getFieldsByOwner(username));
        model.addAttribute("username", username);
        model.addAttribute("fullName", session.getAttribute("fullName"));
        return "crops";
    }
    
    @PostMapping("/crops/add")
    public String addCropSchedule(@RequestParam String fieldId, @RequestParam String cropName,
                                 @RequestParam String plantingDate, @RequestParam String expectedHarvestDate,
                                 HttpSession session) {
        String username = (String) session.getAttribute("user");
        
        CropSchedule schedule = new CropSchedule(null, fieldId, cropName, 
                                               java.time.LocalDate.parse(plantingDate), 
                                               java.time.LocalDate.parse(expectedHarvestDate), 
                                               username);
        cropScheduleService.saveSchedule(schedule);
        
        return "redirect:/crops";
    }
    
    @GetMapping("/monitoring")
    public String viewMonitoring(HttpSession session, Model model) {
        String username = (String) session.getAttribute("user");
        if (username == null || !"FARMER".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        
        model.addAttribute("schedules", cropScheduleService.getSchedulesByOwner(username));
        model.addAttribute("username", username);
        model.addAttribute("fullName", session.getAttribute("fullName"));
        return "monitoring";
    }
    
    @PostMapping("/observations/add")
    public String addObservation(@RequestParam String scheduleId, @RequestParam String observationDate,
                                @RequestParam String growthStage, @RequestParam String temperature,
                                @RequestParam String pestIssues, @RequestParam String notes,
                                HttpSession session) {
        String username = (String) session.getAttribute("user");
        
        // Create observation (simplified - would normally save to database)
        // For now, just redirect back to monitoring
        
        return "redirect:/monitoring";
    }
    
    @GetMapping("/reports")
    public String viewReports(HttpSession session, Model model) {
        String username = (String) session.getAttribute("user");
        if (username == null || !"FARMER".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        
        model.addAttribute("fields", fieldService.getFieldsByOwner(username));
        model.addAttribute("schedules", cropScheduleService.getSchedulesByOwner(username));
        model.addAttribute("username", username);
        model.addAttribute("fullName", session.getAttribute("fullName"));
        return "reports";
    }
    
    @PostMapping("/reports/generate")
    public String generateReport(@RequestParam String reportType, HttpSession session) {
        String username = (String) session.getAttribute("user");
        // Generate report logic here
        return "redirect:/reports";
    }
    
    @PostMapping("/admin/users/delete")
    public String deleteUser(@RequestParam Long userId, HttpSession session) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        // Delete user logic here
        return "redirect:/admin-dashboard";
    }
    
    @PostMapping("/admin/reports/generate")
    public String generateSystemReport(@RequestParam String reportType, HttpSession session) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        // Generate report logic here
        return "redirect:/admin-dashboard";
    }
    
    @GetMapping("/admin/reports/download")
    public String downloadReport(@RequestParam String reportId, HttpSession session) {
        if (!"ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        // Download PDF logic here
        return "redirect:/admin-dashboard";
    }
    


    @GetMapping("/schedules")
    public String viewSchedules(HttpSession session, Model model) {
        String username = (String) session.getAttribute("user");
        if (username == null || !"FARMER".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }
        
        model.addAttribute("schedules", cropScheduleService.getSchedulesByOwner(username));
        model.addAttribute("fields", fieldService.getFieldsByOwner(username));
        model.addAttribute("username", username);
        model.addAttribute("fullName", session.getAttribute("fullName"));
        return "schedules";
    }

    @PostMapping("/schedules/add")
    public String addSchedule(@RequestParam String fieldId, @RequestParam String cropName,
                             @RequestParam String plantingDate, @RequestParam String expectedHarvestDate,
                             HttpSession session) {
        String username = (String) session.getAttribute("user");
        
        CropSchedule schedule = new CropSchedule(null, fieldId, cropName, 
                                               LocalDate.parse(plantingDate), 
                                               LocalDate.parse(expectedHarvestDate), 
                                               username);
        cropScheduleService.saveSchedule(schedule);
        
        return "redirect:/schedules";
    }

    @PostMapping("/schedules/update-status")
    public String updateScheduleStatus(@RequestParam String scheduleId, @RequestParam String status) {
        CropSchedule schedule = cropScheduleService.getScheduleById(scheduleId);
        if (schedule != null) {
            schedule.setStatus(status);
            cropScheduleService.saveSchedule(schedule);
        }
        return "redirect:/schedules";
    }
}