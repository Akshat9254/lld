package org.design.questions.parkinglot.approach1.model.parking;

import org.design.questions.parkinglot.approach1.model.payment.Payment;
import org.design.questions.parkinglot.approach1.model.vehicle.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingTicket {
    private final String id;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Payment payment;

    public ParkingTicket(String id,
                         Vehicle vehicle,
                         ParkingSpot parkingSpot,
                         LocalDateTime entryTime) {
        this.id = id;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
    }

    public String getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Duration getParkingDuration() {
        return Duration.between(entryTime, exitTime);
    }
}
