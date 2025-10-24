package org.design.questions.foodordering.approach1.payment;

public interface PaymentStrategy {
    void pay(Payment payment) throws PaymentException;
}
