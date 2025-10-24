package org.design.questions.parkinglot.approach1.model.parking;

import org.design.questions.parkinglot.approach1.model.vehicle.Vehicle;
import org.design.questions.parkinglot.approach1.model.vehicle.VehicleType;

import java.math.BigDecimal;
import java.util.Set;

public abstract class ParkingSpot {
    private final String id;
    private Vehicle parkedVehicle;

    public ParkingSpot(String id) {
        this.id = id;
    }

    public boolean isAvailable() {
        return parkedVehicle == null;
    }

    public void parkVehicle(Vehicle vehicle) {
        parkedVehicle = vehicle;
    }

    public void vacate() {
        parkedVehicle = null;
    }

    public String getId() {
        return id;
    }

    public abstract ParkingSpotType getType();
    public abstract BigDecimal perHourParkingFee();
    public abstract boolean canPark(VehicleType vehicleType);
    public abstract Set<VehicleType> getCompatibleVehicleTypes();
}
