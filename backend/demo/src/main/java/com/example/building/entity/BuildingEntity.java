package com.example.building.entity;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "building")
public class BuildingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double requestedTemperature = 20.0;

    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<RoomEntity> rooms = new ArrayList<>();

    public Long getId() { return id; }
    public double getRequestedTemperature() { return requestedTemperature; }
    public void setRequestedTemperature(double requestedTemperature) { this.requestedTemperature = requestedTemperature; }
    public List<RoomEntity> getRooms() { return rooms; }
    public void setRooms(List<RoomEntity> rooms) { this.rooms = rooms; }
    public void addRoom(RoomEntity r) { r.setBuilding(this); rooms.add(r); }
    public void removeRoom(RoomEntity r) { rooms.remove(r); r.setBuilding(null); }
}
