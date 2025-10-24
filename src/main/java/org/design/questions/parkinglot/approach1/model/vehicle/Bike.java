package org.design.questions.parkinglot.approach1.model.vehicle;

public class Bike extends Vehicle{
    public Bike(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.BIKE;
    }
}
