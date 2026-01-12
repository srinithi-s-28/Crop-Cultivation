package com.cropmanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "fields")
public class Field {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fieldName;
    private String location;
    private double areaHectares;
    private String soilType;
    private String ownerUsername;

    public Field() {}

    public Field(Long id, String fieldName, String location, double areaHectares, String soilType, String ownerUsername) {
        this.id = id;
        this.fieldName = fieldName;
        this.location = location;
        this.areaHectares = areaHectares;
        this.soilType = soilType;
        this.ownerUsername = ownerUsername;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getAreaHectares() { return areaHectares; }
    public void setAreaHectares(double areaHectares) { this.areaHectares = areaHectares; }

    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }

    public String getOwnerUsername() { return ownerUsername; }
    public void setOwnerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; }
    
    public String getOwner() { return ownerUsername; }
    public void setOwner(String owner) { this.ownerUsername = owner; }
}