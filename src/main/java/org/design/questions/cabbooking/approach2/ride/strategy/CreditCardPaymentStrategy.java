package org.design.questions.cabbooking.approach2.ride.strategy;

import org.design.questions.cabbooking.approach2.ride.models.Payment;

public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(Payment payment) {
        String message = String.format("Paying: %s via credit card for payment id: %s", payment.amount(), payment.id());
        System.out.println(message);
    }
}
