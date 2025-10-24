package org.design.questions.parkinglot.approach1.model.parking;

import org.design.questions.parkinglot.approach1.service.observer.ParkingSpotEvent;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class ParkingLot {
    private final String id;
    private final Map<String, ParkingFloor> parkingFloors;
    private final Map<String, EntryGate> entryGates;
    private final Map<String, ExitGate> exitGates;

    public ParkingLot(String id,
                      Map<String, ParkingFloor> parkingFloors,
                      Map<String, EntryGate> entryGates,
                      Map<String, ExitGate> exitGates) {
        this.id = id;
        this.parkingFloors = parkingFloors;
        this.entryGates = entryGates;
        this.exitGates = exitGates;
    }

    public void init() {
        List<ParkingSpot> parkingSpots = getAllParkingSpots();
        Consumer<EntryGate> entryGateInitializer = entryGate ->
                parkingSpots.forEach(parkingSpot ->
                        entryGate.publish(
                                new ParkingSpotEvent(ParkingSpotEvent.Type.VACATE, parkingSpot)));
        getAllEntryGates().forEach(entryGateInitializer);
    }

    public String getId() {
        return id;
    }

    public ParkingFloor getParkingFloor(String id) {
        return parkingFloors.get(id);
    }

    public EntryGate getEntryGate(String id) {
        return entryGates.get(id);
    }

    public ExitGate getExitGate(String id) {
        return exitGates.get(id);
    }

    public List<ParkingSpot> getAllParkingSpots() {
        return parkingFloors.values()
                .stream()
                .map(ParkingFloor::getAllParkingSpots)
                .flatMap(List::stream)
                .toList();
    }

    public List<EntryGate> getAllEntryGates() {
        return entryGates.values()
                .stream()
                .toList();
    }

    public List<ExitGate> getAllExitGates() {
        return exitGates.values()
                .stream()
                .toList();
    }
}
