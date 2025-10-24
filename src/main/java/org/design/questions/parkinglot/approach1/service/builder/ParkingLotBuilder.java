package org.design.questions.parkinglot.approach1.service.builder;

import org.design.questions.parkinglot.approach1.model.parking.EntryGate;
import org.design.questions.parkinglot.approach1.model.parking.ExitGate;
import org.design.questions.parkinglot.approach1.model.parking.ParkingFloor;
import org.design.questions.parkinglot.approach1.model.parking.ParkingLot;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotBuilder {
    private String id;
    private final Map<String, ParkingFloor> parkingFloors;
    private final Map<String, EntryGate> entryGates;
    private final Map<String, ExitGate> exitGates;

    public ParkingLotBuilder() {
        this.parkingFloors = new HashMap<>();
        this.entryGates = new HashMap<>();
        this.exitGates = new HashMap<>();
    }

    public ParkingLotBuilder id(String id) {
        this.id = id;
        return this;
    }

    public ParkingLotBuilder addParkingFloor(ParkingFloor parkingFloor) {
        parkingFloors.put(parkingFloor.getId(), parkingFloor);
        return this;
    }

    public ParkingLotBuilder addEntryGate(EntryGate entryGate) {
        entryGates.put(entryGate.getId(), entryGate);
        return this;
    }

    public ParkingLotBuilder addExitGate(ExitGate exitGate) {
        exitGates.put(exitGate.getId(), exitGate);
        return this;
    }

    public ParkingLot build() {
        return new ParkingLot(
                id,
                parkingFloors,
                entryGates,
                exitGates
        );
    }
}
