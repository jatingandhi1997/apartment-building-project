package com.example.building.model;

import java.util.ArrayList;
import java.util.List;

public class Building {
    private double requestedTemperature = 20.0;
    private List<Room> rooms = new ArrayList<>();

    public Building() {}

    public double getRequestedTemperature() { return requestedTemperature; }
    public void setRequestedTemperature(double requestedTemperature) { this.requestedTemperature = requestedTemperature; }
    public List<Room> getRooms() { return rooms; }
    public void setRooms(List<Room> rooms) { this.rooms = rooms; }

    public void addRoom(Room r) { rooms.add(r); }
    public void removeRoomById(String id) { rooms.removeIf(r -> r.getId().equals(id)); }
    public Room findRoom(String id) { return rooms.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null); }
}
