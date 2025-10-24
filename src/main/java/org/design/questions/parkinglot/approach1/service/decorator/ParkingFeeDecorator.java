package org.design.questions.parkinglot.approach1.service.decorator;

public abstract class ParkingFeeDecorator implements ParkingFeeCalculator {
    private final ParkingFeeCalculator wrapped;

    public ParkingFeeDecorator(ParkingFeeCalculator wrapped) {
        this.wrapped = wrapped;
    }
}
