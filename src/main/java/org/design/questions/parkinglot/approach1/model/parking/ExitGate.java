package org.design.questions.parkinglot.approach1.model.parking;

import org.design.questions.parkinglot.approach1.model.payment.Payment;
import org.design.questions.parkinglot.approach1.service.decorator.DefaultParkingFeeCalculator;
import org.design.questions.parkinglot.approach1.service.decorator.ParkingFeeCalculator;
import org.design.questions.parkinglot.approach1.service.factory.LoggerFactory;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEvent;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEventObserver;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEventPublisher;
import org.design.questions.parkinglot.approach1.service.strategy.PaymentStrategy;
import org.design.questions.parkinglot.approach1.utils.Logger;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;

public class ExitGate implements ParkingSpotEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(ExitGate.class);

    private final String id;
    private final PaymentStrategy paymentStrategy;
    private final List<Function<ParkingFeeCalculator, ParkingFeeCalculator>> parkingFeeDecoratorChain;
    private final List<ParkingSpotEventObserver> parkingSpotEventObservers;

    public ExitGate(String id, PaymentStrategy paymentStrategy, List<Function<ParkingFeeCalculator, ParkingFeeCalculator>> parkingFeeDecoratorChain) {
        this.id = id;
        this.paymentStrategy = paymentStrategy;
        this.parkingFeeDecoratorChain = parkingFeeDecoratorChain;
        this.parkingSpotEventObservers = new ArrayList<>();
    }

    public ExitGate(String id, PaymentStrategy paymentStrategy) {
        this(id, paymentStrategy, Collections.emptyList());
    }

    private BigDecimal calculateParkingFee(ParkingTicket parkingTicket) {
        Duration parkingDuration = parkingTicket.getParkingDuration();
        ParkingFeeCalculator parkingFeeCalculator = new DefaultParkingFeeCalculator(parkingTicket.getParkingSpot());

        for(Function<ParkingFeeCalculator, ParkingFeeCalculator> decorator: parkingFeeDecoratorChain) {
            parkingFeeCalculator = decorator.apply(parkingFeeCalculator);
        }

        return parkingFeeCalculator.calculateFee(parkingDuration);
    }

    public void collectPayment(ParkingTicket parkingTicket) {
        int hours = ThreadLocalRandom.current().nextInt(2, 6);
        log.info("Vehicle: " + parkingTicket.getVehicle().getLicensePlate() + " parked for " + hours + " hrs.");
        parkingTicket.setExitTime(LocalDateTime.now().plusHours(hours));

        BigDecimal parkingFee = calculateParkingFee(parkingTicket);
        Payment payment = paymentStrategy.pay(parkingTicket, parkingFee);
        parkingTicket.setPayment(payment);
        payment.markCompleted();
    }

    public String getId() {
        return id;
    }

    @Override
    public void register(ParkingSpotEventObserver observer) {
        parkingSpotEventObservers.add(observer);
    }

    @Override
    public void publish(ParkingSpotEvent event) {
        parkingSpotEventObservers.forEach(observer ->
                observer.onParkingSpotEvent(event));
    }
}
