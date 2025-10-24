package org.design.questions.parkinglot.approach1.model.vehicle;

public class SUV extends Vehicle {

    public SUV(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.SUV;
    }
}
