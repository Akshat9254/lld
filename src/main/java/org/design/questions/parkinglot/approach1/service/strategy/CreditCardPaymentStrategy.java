package org.design.questions.parkinglot.approach1.service.strategy;

import org.design.questions.parkinglot.approach1.model.parking.ParkingTicket;
import org.design.questions.parkinglot.approach1.model.payment.Payment;
import org.design.questions.parkinglot.approach1.model.payment.PaymentMethod;
import org.design.questions.parkinglot.approach1.service.factory.LoggerFactory;
import org.design.questions.parkinglot.approach1.utils.Logger;

import java.math.BigDecimal;
import java.util.UUID;

public class CreditCardPaymentStrategy implements PaymentStrategy{
    private static final Logger log = LoggerFactory.getLogger(CreditCardPaymentStrategy.class);

    @Override
    public Payment pay(ParkingTicket parkingTicket, BigDecimal amount) {
        log.info("Paid: " + amount + " via credit card for ParkingTicket: " + parkingTicket.getId());
        return new Payment(
                UUID.randomUUID().toString(),
                amount,
                parkingTicket,
                PaymentMethod.CREDIT_CARD
        );
    }
}
