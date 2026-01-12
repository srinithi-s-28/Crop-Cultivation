package com.cropmanagement.controller;

import com.cropmanagement.model.CropSchedule;
import com.cropmanagement.service.CropScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "*")
public class ScheduleRestController {

    @Autowired
    private CropScheduleService cropScheduleService;

    @GetMapping
    public ResponseEntity<List<CropSchedule>> getSchedules(HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }
        
        List<CropSchedule> schedules = cropScheduleService.getSchedulesByOwner(username);
        return ResponseEntity.ok(schedules);
    }

    @GetMapping("/upcoming-harvests")
    public ResponseEntity<List<CropSchedule>> getUpcomingHarvests(@RequestParam(defaultValue = "30") int days, HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }
        
        List<CropSchedule> schedules = cropScheduleService.getUpcomingHarvests(username, days);
        return ResponseEntity.ok(schedules);
    }

    @PostMapping
    public ResponseEntity<CropSchedule> createSchedule(@RequestBody CropSchedule schedule, HttpSession session) {
        String username = (String) session.getAttribute("user");
        if (username == null) {
            return ResponseEntity.status(401).build();
        }
        
        schedule.setOwner(username);
        CropSchedule savedSchedule = cropScheduleService.saveSchedule(schedule);
        return ResponseEntity.ok(savedSchedule);
    }
}