package com.example.building.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;

public class SetRequestedTemperatureRequest {
    @DecimalMin("5.0") @DecimalMax("40.0")
    private Double requestedTemperature;
    public Double getRequestedTemperature() { return requestedTemperature; }
    public void setRequestedTemperature(Double requestedTemperature) { this.requestedTemperature = requestedTemperature; }
}
