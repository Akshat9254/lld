package org.design.questions.cabbooking.approach2.ride.strategy;

import org.design.questions.cabbooking.approach2.ride.models.Payment;

public interface PaymentStrategy {
    void pay(Payment payment);
}
