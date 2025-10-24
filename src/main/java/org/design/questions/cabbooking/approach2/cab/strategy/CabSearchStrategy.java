package org.design.questions.cabbooking.approach2.cab.strategy;

import org.design.questions.cabbooking.approach2.common.models.Location;

import java.util.List;

public interface CabSearchStrategy {
    List<String> searchCabs(Location from, int k);
}
