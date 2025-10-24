package org.design.questions.cabbooking.approach2.ride.models;

import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.common.models.Location;
import org.design.questions.cabbooking.approach2.common.models.User;

public record RideRequest(
        User user,
        String cabNumber,
        Location from,
        Location to
) {
}
