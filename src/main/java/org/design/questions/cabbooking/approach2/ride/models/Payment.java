package org.design.questions.cabbooking.approach2.ride.models;

import org.design.questions.cabbooking.approach2.ride.strategy.PaymentStrategy;

import java.math.BigDecimal;

public record Payment(String id, BigDecimal amount, Ride ride, PaymentStrategy strategy) {
    public void pay() {
        strategy.pay(this);
    }
}
