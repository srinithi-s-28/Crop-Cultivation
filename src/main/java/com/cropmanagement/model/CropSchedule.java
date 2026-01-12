package com.cropmanagement.model;

import java.time.LocalDate;

public class CropSchedule {
    private String id;
    private String fieldId;
    private String cropName;
    private LocalDate plantingDate;
    private LocalDate expectedHarvestDate;
    private String status; // PLANNED, PLANTED, GROWING, HARVESTED
    private String notes;
    private String ownerUsername;

    public CropSchedule() {}

    public CropSchedule(String id, String fieldId, String cropName, LocalDate plantingDate, 
                       LocalDate expectedHarvestDate, String ownerUsername) {
        this.id = id;
        this.fieldId = fieldId;
        this.cropName = cropName;
        this.plantingDate = plantingDate;
        this.expectedHarvestDate = expectedHarvestDate;
        this.status = "PLANNED";
        this.ownerUsername = ownerUsername;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFieldId() { return fieldId; }
    public void setFieldId(String fieldId) { this.fieldId = fieldId; }

    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }

    public LocalDate getPlantingDate() { return plantingDate; }
    public void setPlantingDate(LocalDate plantingDate) { this.plantingDate = plantingDate; }

    public LocalDate getExpectedHarvestDate() { return expectedHarvestDate; }
    public void setExpectedHarvestDate(LocalDate expectedHarvestDate) { this.expectedHarvestDate = expectedHarvestDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getOwnerUsername() { return ownerUsername; }
    public void setOwnerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; }
    
    public String getOwner() { return ownerUsername; }
    public void setOwner(String owner) { this.ownerUsername = owner; }
    
    public LocalDate getActualHarvestDate() { return null; } // Placeholder for now
}