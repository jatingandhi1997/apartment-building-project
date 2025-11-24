package com.example.building.dto;

import jakarta.validation.constraints.NotBlank;

public class AddCommonRoomRequest {
    @NotBlank
    private String id;
    @NotBlank
    private String type;
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
