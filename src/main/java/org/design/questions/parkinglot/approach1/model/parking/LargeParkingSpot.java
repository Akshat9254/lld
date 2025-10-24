package org.design.questions.parkinglot.approach1.model.parking;

import org.design.questions.parkinglot.approach1.model.vehicle.VehicleType;

import java.math.BigDecimal;
import java.util.Set;

public class LargeParkingSpot extends ParkingSpot{
    private static final BigDecimal PER_HOUR_FEE = BigDecimal.valueOf(10);

    private static final Set<VehicleType> compatibleVehiclesTypes = Set.of(
            VehicleType.SUV
    );

    public LargeParkingSpot(String id) {
        super(id);
    }

    @Override
    public ParkingSpotType getType() {
        return ParkingSpotType.LARGE;
    }

    @Override
    public BigDecimal perHourParkingFee() {
        return PER_HOUR_FEE;
    }

    @Override
    public boolean canPark(VehicleType vehicleType) {
        return compatibleVehiclesTypes.contains(vehicleType);
    }

    @Override
    public Set<VehicleType> getCompatibleVehicleTypes() {
        return compatibleVehiclesTypes;
    }
}
