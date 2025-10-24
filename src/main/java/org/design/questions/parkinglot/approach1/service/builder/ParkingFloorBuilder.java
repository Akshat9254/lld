package org.design.questions.parkinglot.approach1.service.builder;

import org.design.questions.parkinglot.approach1.model.parking.ParkingFloor;
import org.design.questions.parkinglot.approach1.model.parking.ParkingSpot;

import java.util.HashMap;
import java.util.Map;

public class ParkingFloorBuilder {
    private String id;
    private final Map<String, ParkingSpot> parkingSpots;

    public ParkingFloorBuilder() {
        this.parkingSpots = new HashMap<>();
    }

    public ParkingFloorBuilder id(String id) {
        this.id = id;
        return this;
    }

    public ParkingFloorBuilder addParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.put(parkingSpot.getId(), parkingSpot);
        return this;
    }

    public ParkingFloor build() {
        return new ParkingFloor(
                id,
                parkingSpots
        );
    }
}
