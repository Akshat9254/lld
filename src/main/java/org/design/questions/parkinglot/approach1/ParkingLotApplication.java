package org.design.questions.parkinglot.approach1;

import org.design.questions.parkinglot.approach1.model.parking.CompactParkingSpot;
import org.design.questions.parkinglot.approach1.model.parking.EntryGate;
import org.design.questions.parkinglot.approach1.model.parking.ExitGate;
import org.design.questions.parkinglot.approach1.model.parking.LargeParkingSpot;
import org.design.questions.parkinglot.approach1.model.parking.MediumParkingSpot;
import org.design.questions.parkinglot.approach1.model.parking.ParkingLot;
import org.design.questions.parkinglot.approach1.model.parking.ParkingTicket;
import org.design.questions.parkinglot.approach1.model.vehicle.HatchBack;
import org.design.questions.parkinglot.approach1.model.vehicle.Vehicle;
import org.design.questions.parkinglot.approach1.service.builder.ParkingFloorBuilder;
import org.design.questions.parkinglot.approach1.service.builder.ParkingLotBuilder;
import org.design.questions.parkinglot.approach1.service.decorator.FlatSurchargeParkingFeeDecorator;
import org.design.questions.parkinglot.approach1.service.decorator.ParkingFeeCalculator;
import org.design.questions.parkinglot.approach1.service.strategy.CreditCardPaymentStrategy;
import org.design.questions.parkinglot.approach1.service.strategy.NearestFirstParkingStrategy;
import org.design.questions.parkinglot.approach1.service.strategy.ParkingStrategy;
import org.design.questions.parkinglot.approach1.service.strategy.PaymentStrategy;
import org.design.questions.parkinglot.approach1.utils.IdGenerator;
import org.design.questions.parkinglot.approach1.utils.SequentialIdGenerator;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Function;

public class ParkingLotApplication {
    public static void main(String[] args) {
        IdGenerator parkingFloorIdGenerator = new SequentialIdGenerator();
        IdGenerator parkingSpotIdGenerator = new SequentialIdGenerator();
        IdGenerator entryGateIdGenerator = new SequentialIdGenerator();
        IdGenerator exitGateIdGenerator = new SequentialIdGenerator();
        IdGenerator parkingTicketIdGenerator = new SequentialIdGenerator();

        ParkingStrategy nearestFirstParkingStrategy = new NearestFirstParkingStrategy();
        PaymentStrategy creditCardPaymentStrategy = new CreditCardPaymentStrategy();

        List<Function<ParkingFeeCalculator, ParkingFeeCalculator>> parkingFeeDecorators = List.of(
            parkingFeeCalculator -> new FlatSurchargeParkingFeeDecorator(parkingFeeCalculator, BigDecimal.valueOf(10)),
            parkingFeeCalculator -> new FlatSurchargeParkingFeeDecorator(parkingFeeCalculator, BigDecimal.valueOf(5))
        );

        ParkingLot parkingLot = new ParkingLotBuilder()
                .id("Parking Lot 1")
                .addEntryGate(new EntryGate(entryGateIdGenerator.id(), nearestFirstParkingStrategy, parkingTicketIdGenerator))
                .addExitGate(new ExitGate(exitGateIdGenerator.id(), creditCardPaymentStrategy, parkingFeeDecorators))
                .addParkingFloor(new ParkingFloorBuilder()
                        .id(parkingFloorIdGenerator.id())
                        .addParkingSpot(new LargeParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new LargeParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new MediumParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new MediumParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new MediumParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new CompactParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new CompactParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new CompactParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new CompactParkingSpot(parkingSpotIdGenerator.id()))
                        .build()
                )
                .addParkingFloor(new ParkingFloorBuilder()
                        .id(parkingFloorIdGenerator.id())
                        .addParkingSpot(new LargeParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new LargeParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new MediumParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new MediumParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new MediumParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new MediumParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new CompactParkingSpot(parkingSpotIdGenerator.id()))
                        .addParkingSpot(new CompactParkingSpot(parkingSpotIdGenerator.id()))
                        .build()
                )
                .build();
        parkingLot.getAllEntryGates()
                .forEach(nearestFirstParkingStrategy::subscribe);
        parkingLot.getAllExitGates()
                .forEach(nearestFirstParkingStrategy::subscribe);

        parkingLot.init();

        Vehicle maurati = new HatchBack("UP64QW5770");
        EntryGate entryGate = parkingLot.getEntryGate("1");
        ParkingTicket parkingTicket = entryGate.genrateParkingTicket(maurati);
        parkingTicket.getParkingSpot().parkVehicle(maurati);
        parkingTicket.getParkingSpot().vacate();
        ExitGate exitGate = parkingLot.getExitGate("1");
        exitGate.collectPayment(parkingTicket);
    }
}
