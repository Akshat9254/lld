package org.design.questions.parkinglot.approach1.service.observer;

public interface ParkingSpotEventObserver {
    void onParkingSpotEvent(ParkingSpotEvent parkingSpotEvent);
    default void subscribe(ParkingSpotEventPublisher publisher) {
        publisher.register(this);
    }
}
