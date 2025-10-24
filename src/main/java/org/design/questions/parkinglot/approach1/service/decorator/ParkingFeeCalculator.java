package org.design.questions.parkinglot.approach1.service.decorator;

import java.math.BigDecimal;
import java.time.Duration;

public interface ParkingFeeCalculator {
    BigDecimal calculateFee(Duration duration);
}
