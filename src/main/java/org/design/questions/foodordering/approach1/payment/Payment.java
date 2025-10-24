package org.design.questions.foodordering.approach1.payment;

import org.design.questions.foodordering.approach1.order.Order;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {
    private final String id;
    private final BigDecimal amount;
    private final Order order;
    private final LocalDateTime createdAt;
    private final PaymentStrategy paymentStrategy;

    public Payment(String id, BigDecimal amount, Order order, PaymentStrategy paymentStrategy) {
        this.id = id;
        this.amount = amount;
        this.order = order;
        this.createdAt = LocalDateTime.now();
        this.paymentStrategy = paymentStrategy;
    }

    public boolean doPayment() {
        try {
            paymentStrategy.pay(this);
            System.out.println("Payment: " + id + " completed");
            return true;
        } catch (PaymentException e) {
            System.out.println("Error in processing payment: " + id);
            return false;
        }
    }
}
