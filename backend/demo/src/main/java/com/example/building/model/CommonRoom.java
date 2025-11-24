package com.example.building.model;

public class CommonRoom extends Room {
    private String type; // Gym, Library, Laundry

    public CommonRoom() { super(); }
    public CommonRoom(String id, String type) { super(id); this.type = type; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
