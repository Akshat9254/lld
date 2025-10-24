package org.design.questions.parkinglot.approach1.model.payment;

import org.design.questions.parkinglot.approach1.model.parking.ParkingTicket;

import java.math.BigDecimal;

public class Payment {
    private final String id;
    private final BigDecimal amount;
    private final ParkingTicket parkingTicket;
    private final PaymentMethod method;
    private PaymentStatus status;

    public Payment(String id, BigDecimal amount, ParkingTicket parkingTicket, PaymentMethod method) {
        this.id = id;
        this.amount = amount;
        this.parkingTicket = parkingTicket;
        this.status = PaymentStatus.PENDING;
        this.method = method;
    }

    public void markCompleted() {
        this.status = PaymentStatus.COMPLETED;
    }

    public void markRejected() {
        this.status = PaymentStatus.REJECTED;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public ParkingTicket getParkingTicket() {
        return parkingTicket;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public PaymentStatus getStatus() {
        return status;
    }
}
