package org.design.questions.parkinglot.approach1.service.decorator;

import org.design.questions.parkinglot.approach1.model.parking.ParkingSpot;

import java.math.BigDecimal;
import java.time.Duration;

public class DefaultParkingFeeCalculator implements ParkingFeeCalculator {
    private final ParkingSpot parkingSpot;

    public DefaultParkingFeeCalculator(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    @Override
    public BigDecimal calculateFee(Duration duration) {
        BigDecimal perHourParkingFee = parkingSpot.perHourParkingFee();
        return perHourParkingFee.multiply(BigDecimal.valueOf(duration.toHours()));
    }
}
