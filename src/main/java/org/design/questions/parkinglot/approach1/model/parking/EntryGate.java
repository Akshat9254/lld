package org.design.questions.parkinglot.approach1.model.parking;

import org.design.questions.parkinglot.approach1.exception.ParkingSpotNotAvailableException;
import org.design.questions.parkinglot.approach1.model.vehicle.Vehicle;
import org.design.questions.parkinglot.approach1.service.factory.LoggerFactory;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEvent;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEventObserver;
import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEventPublisher;
import org.design.questions.parkinglot.approach1.service.strategy.ParkingStrategy;
import org.design.questions.parkinglot.approach1.utils.IdGenerator;
import org.design.questions.parkinglot.approach1.utils.Logger;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EntryGate implements ParkingSpotEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(EntryGate.class);

    private final String id;
    private final ParkingStrategy parkingStrategy;
    private final IdGenerator idGenerator;
    private final List<ParkingSpotEventObserver> parkingSpotEventObservers;

    public EntryGate(String id, ParkingStrategy parkingStrategy, IdGenerator idGenerator) {
        this.id = id;
        this.parkingStrategy = parkingStrategy;
        this.idGenerator = idGenerator;
        this.parkingSpotEventObservers = new ArrayList<>();
    }

    public ParkingTicket genrateParkingTicket(Vehicle vehicle) {
        log.info("Generating new ParkingTicket for Vehicle: " + vehicle.getLicensePlate());
        ParkingSpot parkingSpot = parkingStrategy.findParkingSpot(vehicle.getType())
                .orElseThrow(() -> ParkingSpotNotAvailableException.forType(vehicle.getType()));
        log.info("Allocating ParkingSpot: " + parkingSpot.getId());
        return new ParkingTicket(
            idGenerator.id(),
            vehicle,
            parkingSpot,
            LocalDateTime.now()
        );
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
