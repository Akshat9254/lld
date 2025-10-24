package org.design.questions.parkinglot.approach1.service.decorator;

import java.math.BigDecimal;
import java.time.Duration;

public class FlatSurchargeParkingFeeDecorator extends ParkingFeeDecorator{
    private final ParkingFeeCalculator wrapped;
    private final BigDecimal flatSurcharge;

    public FlatSurchargeParkingFeeDecorator(ParkingFeeCalculator wrapped, BigDecimal flatSurcharge) {
        super(wrapped);
        this.wrapped = wrapped;
        this.flatSurcharge = flatSurcharge;
    }

    @Override
    public BigDecimal calculateFee(Duration duration) {
        BigDecimal parkingFee = wrapped.calculateFee(duration);
        return parkingFee.add(flatSurcharge);
    }
}
