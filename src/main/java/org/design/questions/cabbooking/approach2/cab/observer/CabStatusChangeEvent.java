package org.design.questions.cabbooking.approach2.cab.observer;

import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.cab.models.CabStatusChangeType;

public record CabStatusChangeEvent(Cab cab, CabStatusChangeType statusChangeType) {
}
