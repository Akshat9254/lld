package org.design.questions.parkinglot.approach1.model.vehicle;

public class HatchBack extends Vehicle {
    public HatchBack(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.HATCHBACK;
    }
}
