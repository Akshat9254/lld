package org.design.questions.parkinglot.approach1.exception;

import org.design.questions.parkinglot.approach1.model.vehicle.VehicleType;

public class ParkingSpotNotAvailableException extends RuntimeException {
    public ParkingSpotNotAvailableException(String message) {
        super(message);
    }

    public static ParkingSpotNotAvailableException forType(VehicleType vehicleType) {
        return new ParkingSpotNotAvailableException("No Parking Spot Found for " + vehicleType.name());
    }
}
