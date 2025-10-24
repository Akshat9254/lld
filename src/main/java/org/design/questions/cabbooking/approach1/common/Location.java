package org.design.questions.cabbooking.approach1.common;

public record Location(
        double x,
        double y
) {

    public double getDistance(Location fromLocation) {
        return Math.sqrt(Math.pow(fromLocation.x() - x, 2) * Math.pow(fromLocation.y() - y, 2));
    }
}
