package org.design.questions.parkinglot.approach1.service.strategy;

import org.design.questions.parkinglot.approach1.model.parking.ParkingTicket;
import org.design.questions.parkinglot.approach1.model.payment.Payment;

import java.math.BigDecimal;

public interface PaymentStrategy {
    Payment pay(ParkingTicket parkingTicket, BigDecimal amount);
}
