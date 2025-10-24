package org.design.questions.cabbooking.approach2.cab.observer;

import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.common.models.Location;

public record CabLocationChangeEvent(Cab cab, Location from, Location to) {
}
