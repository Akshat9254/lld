package org.design.questions.cabbooking.approach2.cab.models;

import org.design.questions.cabbooking.approach2.common.models.Driver;
import org.design.questions.cabbooking.approach2.common.models.Location;

import java.math.BigDecimal;

public class HatchBack extends Cab implements Cloneable {
    public HatchBack(String registrationNumber) {
        super(registrationNumber);
    }

    public HatchBack(String registrationNumber, Location location, Driver driver) {
        super(registrationNumber, location, driver);
    }

    public HatchBack(String registrationNumber, Location location) {
        super(registrationNumber, location);
    }

    @Override
    public CabType getType() {
        return CabType.HATCHBACK;
    }

    @Override
    public BigDecimal getPerKmFare() {
        return BigDecimal.valueOf(25);
    }

    @Override
    public HatchBack clone() throws CloneNotSupportedException {
        return new HatchBack(getRegistrationNumber(), getLocation(), getDriver());
    }
}
