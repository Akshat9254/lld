package org.design.questions.cabbooking.approach2.common.models;

import java.math.BigDecimal;

public record Location(BigDecimal latitude, BigDecimal longitude) {
    public BigDecimal distance(Location location) {
        BigDecimal horizontalDistance = this.latitude.subtract(location.latitude).abs();
        BigDecimal verticalDistance = this.longitude.subtract(location.longitude).abs();
        return horizontalDistance.add(verticalDistance);
    }
}
