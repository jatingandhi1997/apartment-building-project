package com.example.building.dto;

import jakarta.validation.constraints.NotBlank;

public class AddApartmentRequest {
    @NotBlank
    private String id;
    @NotBlank
    private String ownerName;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
}
