package com.cropmanagement.service;

import com.cropmanagement.model.CropSchedule;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CropScheduleService {
    private Map<String, CropSchedule> schedules = new HashMap<>();
    private int nextId = 1;

    public List<CropSchedule> getSchedulesByOwner(String username) {
        return schedules.values().stream()
                .filter(schedule -> schedule.getOwnerUsername().equals(username))
                .collect(Collectors.toList());
    }

    public List<CropSchedule> getAllSchedules() {
        return new ArrayList<>(schedules.values());
    }

    public CropSchedule getScheduleById(String id) {
        return schedules.get(id);
    }

    public CropSchedule saveSchedule(CropSchedule schedule) {
        if (schedule.getId() == null) {
            schedule.setId(String.valueOf(nextId++));
        }
        schedules.put(schedule.getId(), schedule);
        return schedule;
    }

    public void deleteSchedule(String id) {
        schedules.remove(id);
    }

    public List<CropSchedule> getUpcomingHarvests(String username, int days) {
        java.time.LocalDate cutoffDate = java.time.LocalDate.now().plusDays(days);
        return schedules.values().stream()
                .filter(schedule -> schedule.getOwnerUsername().equals(username))
                .filter(schedule -> schedule.getExpectedHarvestDate() != null)
                .filter(schedule -> schedule.getExpectedHarvestDate().isBefore(cutoffDate) || schedule.getExpectedHarvestDate().isEqual(cutoffDate))
                .filter(schedule -> schedule.getActualHarvestDate() == null)
                .collect(Collectors.toList());
    }
}