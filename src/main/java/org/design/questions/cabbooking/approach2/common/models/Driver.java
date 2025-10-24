package org.design.questions.cabbooking.approach2.common.models;

import org.design.questions.cabbooking.approach2.cab.models.Cab;

public class Driver {
    private final String name;
    private Cab cab;

    public Driver(String name) {
        this.name = name;
    }

    public Driver(String name, Cab cab) {
        this.name = name;
        this.cab = cab;
    }

    public String getName() {
        return name;
    }

    public Cab getCab() {
        return cab;
    }

    public void setCab(Cab cab) {
        this.cab = cab;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "name='" + name + '\'' +
                '}';
    }
}
