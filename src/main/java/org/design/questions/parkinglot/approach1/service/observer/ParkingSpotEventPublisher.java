package org.design.questions.parkinglot.approach1.service.observer;

public interface ParkingSpotEventPublisher {
    void register(ParkingSpotEventObserver observer);
    void publish(ParkingSpotEvent event);
}