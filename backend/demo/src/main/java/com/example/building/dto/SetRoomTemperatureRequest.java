package com.example.building.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class SetRoomTemperatureRequest {
    @NotNull
    @DecimalMin("-50.0") @DecimalMax("100.0")
    private Double temperature;
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
}
