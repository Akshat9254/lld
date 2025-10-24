package org.design.questions.cabbooking.approach2.cab.models;

import org.design.questions.cabbooking.approach2.common.models.Driver;
import org.design.questions.cabbooking.approach2.common.models.Location;

import java.math.BigDecimal;

public class SUV extends Cab {
    public SUV(String registrationNumber) {
        super(registrationNumber);
    }

    public SUV(String registrationNumber, Location location, Driver driver) {
        super(registrationNumber, location, driver);
    }

    public SUV(String registrationNumber, Location location) {
        super(registrationNumber, location);
    }

    @Override
    public CabType getType() {
        return CabType.SUV;
    }

    @Override
    public BigDecimal getPerKmFare() {
        return BigDecimal.valueOf(60);
    }
}
