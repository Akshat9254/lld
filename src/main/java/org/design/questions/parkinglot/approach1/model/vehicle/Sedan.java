package org.design.questions.parkinglot.approach1.model.vehicle;

public class Sedan extends Vehicle {
    public Sedan(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.SEDAN;
    }
}
