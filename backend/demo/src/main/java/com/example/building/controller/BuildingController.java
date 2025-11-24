package com.example.building.controller;

import com.example.building.dto.*;
import com.example.building.entity.BuildingEntity;
import com.example.building.entity.RoomEntity;
import com.example.building.service.BuildingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/building")
public class BuildingController {
    private final BuildingService svc;

    public BuildingController(BuildingService svc) { this.svc = svc; }

    @GetMapping
    public BuildingEntity getBuilding() { return svc.getBuilding(); }

    @PostMapping("/requestedTemperature")
    public ResponseEntity<?> setRequested(@Valid @RequestBody SetRequestedTemperatureRequest body) {
        if (body.getRequestedTemperature()==null) return ResponseEntity.badRequest().body("missing requestedTemperature");
        BuildingEntity b = svc.setRequestedTemperature(body.getRequestedTemperature());
        return ResponseEntity.ok(b);
    }

    @PostMapping("/apartment")
    public ResponseEntity<?> addApartment(@Valid @RequestBody AddApartmentRequest r) {
        RoomEntity created = svc.addApartment(r.getId(), r.getOwnerName());
        return ResponseEntity.ok(created);
    }

    @PostMapping("/commonroom")
    public ResponseEntity<?> addCommonRoom(@Valid @RequestBody AddCommonRoomRequest r) {
        RoomEntity created = svc.addCommonRoom(r.getId(), r.getType());
        return ResponseEntity.ok(created);
    }

    @DeleteMapping("/room/{id}")
    public ResponseEntity<?> deleteRoom(@PathVariable String id) {
        svc.removeRoom(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/room")
    public ResponseEntity<?> updateRoom(@Valid @RequestBody UpdateRoomRequest r) {
        RoomEntity updated = svc.updateRoomFields(r.getId(), r.getTemperature(), r.getTolerance(), r.getOwnerName(), r.getCommonType());
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/room/{id}/temperature")
    public ResponseEntity<?> setRoomTemperature(@PathVariable String id, @Valid @RequestBody SetRoomTemperatureRequest req) {
        RoomEntity updated = svc.setRoomTemperature(id, req.getTemperature());
        if (updated==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }
}
