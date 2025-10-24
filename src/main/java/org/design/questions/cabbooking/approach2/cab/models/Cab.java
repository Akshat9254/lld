package org.design.questions.cabbooking.approach2.cab.models;

import org.design.questions.cabbooking.approach2.common.models.Driver;
import org.design.questions.cabbooking.approach2.common.models.Location;

import java.math.BigDecimal;


public abstract class Cab {
    private final String registrationNumber;
    private Location location;
    private Driver driver;
    private boolean available;

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Cab(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Cab(String registrationNumber, Location location, Driver driver, boolean available) {
        this.registrationNumber = registrationNumber;
        this.location = location;
        this.driver = driver;
        this.available = available;
    }

    public Cab(String registrationNumber, Location location, Driver driver) {
        this(registrationNumber, location, driver, true);
    }

    public Cab(String registrationNumber, Location location) {
        this(registrationNumber, location, null, true);
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    @Override
    public String toString() {
        return "Cab{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", location=" + location +
                ", driver=" + driver +
                ", available=" + available +
                '}';
    }

    public abstract CabType getType();

    public abstract BigDecimal getPerKmFare();
}
