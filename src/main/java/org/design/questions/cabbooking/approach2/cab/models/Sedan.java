package org.design.questions.cabbooking.approach2.cab.models;

import org.design.questions.cabbooking.approach2.common.models.Driver;
import org.design.questions.cabbooking.approach2.common.models.Location;

import java.math.BigDecimal;

public class Sedan extends Cab {
    public Sedan(String registrationNumber) {
        super(registrationNumber);
    }

    public Sedan(String registrationNumber, Location location, Driver driver) {
        super(registrationNumber, location, driver);
    }

    public Sedan(String registrationNumber, Location location) {
        super(registrationNumber, location);
    }

    @Override
    public CabType getType() {
        return CabType.SEDAN;
    }

    @Override
    public BigDecimal getPerKmFare() {
        return BigDecimal.valueOf(40);
    }
}
