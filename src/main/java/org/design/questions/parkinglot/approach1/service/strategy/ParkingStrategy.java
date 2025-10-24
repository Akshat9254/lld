package org.design.questions.parkinglot.approach1.service.strategy;

import org.design.questions.parkinglot.approach1.model.parking.ParkingSpot;
import org.design.questions.parkinglot.approach1.model.vehicle.VehicleType;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEventObserver;

import java.util.Optional;

public interface ParkingStrategy extends ParkingSpotEventObserver {
    Optional<ParkingSpot> findParkingSpot(VehicleType vehicleType);
}
