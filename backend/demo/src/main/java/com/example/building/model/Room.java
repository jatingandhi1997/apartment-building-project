package com.example.building.model;

import java.util.UUID;

public class Room {
    private String id;
    private double temperature;
    private boolean heatingEnabled;
    private boolean coolingEnabled;
    private double tolerance = 0.5; // close enough

    public Room() {
        this.id = UUID.randomUUID().toString();
        this.temperature = 10 + Math.random() * 30; // 10..40
    }

    public Room(String id) {
        this.id = id;
        this.temperature = 10 + Math.random() * 30;
    }

    public String getId() { return id; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public boolean isHeatingEnabled() { return heatingEnabled; }
    public void setHeatingEnabled(boolean heatingEnabled) { this.heatingEnabled = heatingEnabled; }
    public boolean isCoolingEnabled() { return coolingEnabled; }
    public void setCoolingEnabled(boolean coolingEnabled) { this.coolingEnabled = coolingEnabled; }
    public double getTolerance() { return tolerance; }
    public void setTolerance(double tolerance) { this.tolerance = tolerance; }
}
