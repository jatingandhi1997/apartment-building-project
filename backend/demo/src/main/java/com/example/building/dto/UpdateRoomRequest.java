package com.example.building.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

public class UpdateRoomRequest {
    @NotBlank
    private String id;
    @DecimalMin("-50.0") @DecimalMax("100.0")
    private Double temperature;
    private Double tolerance;
    private String ownerName;
    private String commonType;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public Double getTolerance() { return tolerance; }
    public void setTolerance(Double tolerance) { this.tolerance = tolerance; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getCommonType() { return commonType; }
    public void setCommonType(String commonType) { this.commonType = commonType; }
}
