package com.cropmanagement.model;

import java.time.LocalDate;

public class FieldObservation {
    private String id;
    private String scheduleId;
    private LocalDate observationDate;
    private String growthStage;
    private String temperature;
    private String pestIssues;
    private String irrigationDetails;
    private String notes;
    private String ownerUsername;

    public FieldObservation() {}

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getScheduleId() { return scheduleId; }
    public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }

    public LocalDate getObservationDate() { return observationDate; }
    public void setObservationDate(LocalDate observationDate) { this.observationDate = observationDate; }

    public String getGrowthStage() { return growthStage; }
    public void setGrowthStage(String growthStage) { this.growthStage = growthStage; }

    public String getTemperature() { return temperature; }
    public void setTemperature(String temperature) { this.temperature = temperature; }

    public String getPestIssues() { return pestIssues; }
    public void setPestIssues(String pestIssues) { this.pestIssues = pestIssues; }

    public String getIrrigationDetails() { return irrigationDetails; }
    public void setIrrigationDetails(String irrigationDetails) { this.irrigationDetails = irrigationDetails; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getOwnerUsername() { return ownerUsername; }
    public void setOwnerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; }
}