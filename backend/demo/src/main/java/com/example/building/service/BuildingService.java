package com.example.building.service;

import com.example.building.entity.BuildingEntity;
import com.example.building.entity.RoomEntity;
import com.example.building.repository.BuildingRepository;
import com.example.building.repository.RoomRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BuildingService {

    @Autowired
    private BuildingRepository buildingRepository;

    @Autowired
    private RoomRepository roomRepository;

    private BuildingEntity building;

    @PostConstruct
    @Transactional
    public void init() {
        // create default building if not present
        List<BuildingEntity> all = buildingRepository.findAll();
        if (all.isEmpty()) {
            BuildingEntity b = new BuildingEntity();
            b.setRequestedTemperature(25.0);
            RoomEntity a1 = new RoomEntity("101"); a1.setOwnerName("Alice");
            RoomEntity a2 = new RoomEntity("102"); a2.setOwnerName("Bob");
            RoomEntity g = new RoomEntity("gym-1"); g.setCommonType("Gym");
            RoomEntity l = new RoomEntity("lib-1"); l.setCommonType("Library");
            b.addRoom(a1); b.addRoom(a2); b.addRoom(g); b.addRoom(l);
            building = buildingRepository.save(b);
        } else {
            building = all.get(0);
        }
        recalculateAll();
    }

    public BuildingEntity getBuilding() { return buildingRepository.findById(building.getId()).orElse(building); }

    @Transactional
    public BuildingEntity setRequestedTemperature(double t) {
        building.setRequestedTemperature(t);
        building = buildingRepository.save(building);
        recalculateAll();
        return building;
    }

    @Transactional
    public RoomEntity addApartment(String id, String owner) {
        RoomEntity r = new RoomEntity(id);
        r.setOwnerName(owner);
        r.setBuilding(building);
        building.addRoom(r);
        building = buildingRepository.save(building);
        return r;
    }

    @Transactional
    public RoomEntity addCommonRoom(String id, String type) {
        RoomEntity r = new RoomEntity(id);
        r.setCommonType(type);
        r.setBuilding(building);
        building.addRoom(r);
        building = buildingRepository.save(building);
        return r;
    }

    @Transactional
    public void removeRoom(String id) {
        Optional<RoomEntity> or = roomRepository.findById(id);
        or.ifPresent(r -> {
            building.removeRoom(r);
            buildingRepository.save(building);
        });
    }

    @Transactional
    public RoomEntity updateRoomFields(String id, Double temp, Double tolerance, String ownerName, String commonType) {
        RoomEntity r = roomRepository.findById(id).orElse(null);
        if (r == null) return null;
        if (temp != null) r.setTemperature(temp);
        if (tolerance != null) r.setTolerance(tolerance);
        if (ownerName != null) r.setOwnerName(ownerName);
        if (commonType != null) r.setCommonType(commonType);
        r = roomRepository.save(r);
        recalculateForRoom(r);
        return r;
    }

    @Transactional
    public RoomEntity setRoomTemperature(String id, double temp) {
        RoomEntity r = roomRepository.findById(id).orElse(null);
        if (r == null) return null;
        r.setTemperature(temp);
        r = roomRepository.save(r);
        recalculateForRoom(r);
        return r;
    }

    private void recalculateForRoom(RoomEntity r) {
        double requested = building.getRequestedTemperature();
        double tol = r.getTolerance();
        r.setHeatingEnabled(false);
        r.setCoolingEnabled(false);
        if (r.getTemperature() < requested - tol) r.setHeatingEnabled(true);
        else if (r.getTemperature() > requested + tol) r.setCoolingEnabled(true);
        roomRepository.save(r);
    }

    @Transactional
    public void recalculateAll() {
        for (RoomEntity r : building.getRooms()) {
            recalculateForRoom(r);
        }
    }

    // Scheduled: every 10 seconds adjust temperatures slightly
    @Scheduled(fixedRate = 10000)
    @Transactional
    public void scheduledAdjust() {
        double requested = building.getRequestedTemperature();
        for (RoomEntity r : building.getRooms()) {
            if (r.isHeatingEnabled()) r.setTemperature(r.getTemperature() + 0.3 + Math.random()*0.2);
            else if (r.isCoolingEnabled()) r.setTemperature(r.getTemperature() - 0.3 - Math.random()*0.2);
            else {
                double delta = (requested - r.getTemperature()) * 0.02 * Math.random();
                r.setTemperature(r.getTemperature() + delta);
            }
            recalculateForRoom(r);
        }
    }
}
