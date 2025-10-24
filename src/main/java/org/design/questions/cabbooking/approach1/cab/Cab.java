package org.design.questions.cabbooking.approach1.cab;

import org.design.questions.cabbooking.approach1.common.Location;

import java.util.UUID;

public class Cab {
    private final String id;
    private final String number;
    private Location location;
    private boolean isAvailable;

    public Cab(String number, Location location, boolean isAvailable) {
        this.id = UUID.randomUUID().toString();
        this.number = number;
        this.location = location;
        this.isAvailable = isAvailable;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public Location getLocation() {
        return location;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
