package org.design.questions.parkinglot.approach1.service.strategy;

import org.design.questions.parkinglot.approach1.model.parking.ParkingSpot;
import org.design.questions.parkinglot.approach1.model.vehicle.VehicleType;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEvent;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

public class NearestFirstParkingStrategy implements ParkingStrategy {
    private final Map<VehicleType, NavigableSet<ParkingSpot>> availableParkingSpots = new HashMap<>();

    public NearestFirstParkingStrategy() {
        Arrays.stream(VehicleType.values())
                .forEach(vehicleType ->
                        availableParkingSpots.put(vehicleType, new TreeSet<>(Comparator.comparing(ParkingSpot::getId))));
    }

    @Override
    public Optional<ParkingSpot> findParkingSpot(VehicleType vehicleType) {
        return Optional.ofNullable(availableParkingSpots.get(vehicleType)
                .removeFirst());
    }

    @Override
    public void onParkingSpotEvent(ParkingSpotEvent parkingSpotEvent) {
        Set<VehicleType> compatibleVehicleTypes = parkingSpotEvent.parkingSpot()
                .getCompatibleVehicleTypes();
        if (parkingSpotEvent.type() == ParkingSpotEvent.Type.OCCUPIED) {
            compatibleVehicleTypes
                    .forEach(vehicleType -> availableParkingSpots
                            .get(vehicleType)
                            .remove(parkingSpotEvent.parkingSpot()));
        } else {
            compatibleVehicleTypes
                    .forEach(vehicleType -> availableParkingSpots
                            .get(vehicleType)
                            .add(parkingSpotEvent.parkingSpot()));
        }
    }
}
