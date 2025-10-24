package org.design.questions.parkinglot.approach1.model.parking;

import java.util.List;
import java.util.Map;

public class ParkingFloor {
    private final String id;
    private final Map<String, ParkingSpot> parkingSpots;

    public ParkingFloor(String id, Map<String, ParkingSpot> parkingSpots) {
        this.id = id;
        this.parkingSpots = parkingSpots;
    }

    public String getId() {
        return id;
    }

    public ParkingSpot getParkingSpot(String id) {
        return parkingSpots.get(id);
    }

    public List<ParkingSpot> getAllParkingSpots() {
        return parkingSpots.values()
                .stream().toList();
    }
}
