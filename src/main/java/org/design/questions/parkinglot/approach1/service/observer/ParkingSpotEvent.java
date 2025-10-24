package org.design.questions.parkinglot.approach1.service.observer;

import org.design.questions.parkinglot.approach1.model.parking.ParkingSpot;

public record ParkingSpotEvent(Type type,
                               ParkingSpot parkingSpot) {
    public enum Type {
        OCCUPIED,
        VACATE
    }
}
