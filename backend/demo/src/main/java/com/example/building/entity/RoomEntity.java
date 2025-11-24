package com.example.building.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "room")
public class RoomEntity {
    @Id
    private String id;

    private double temperature;
    private boolean heatingEnabled;
    private boolean coolingEnabled;
    private double tolerance = 0.5;

    // subtype fields
    private String ownerName;
    private String commonType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id")
    private BuildingEntity building;

    public RoomEntity() {}

    public RoomEntity(String id) { this.id = id; this.temperature = 10 + Math.random()*30; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public boolean isHeatingEnabled() { return heatingEnabled; }
    public void setHeatingEnabled(boolean heatingEnabled) { this.heatingEnabled = heatingEnabled; }
    public boolean isCoolingEnabled() { return coolingEnabled; }
    public void setCoolingEnabled(boolean coolingEnabled) { this.coolingEnabled = coolingEnabled; }
    public double getTolerance() { return tolerance; }
    public void setTolerance(double tolerance) { this.tolerance = tolerance; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getCommonType() { return commonType; }
    public void setCommonType(String commonType) { this.commonType = commonType; }
    public BuildingEntity getBuilding() { return building; }
    public void setBuilding(BuildingEntity building) { this.building = building; }
}
