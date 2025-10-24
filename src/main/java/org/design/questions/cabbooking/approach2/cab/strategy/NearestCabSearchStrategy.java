package org.design.questions.cabbooking.approach2.cab.strategy;

import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.cab.observer.CabLocationChangeEvent;
import org.design.questions.cabbooking.approach2.cab.observer.CabLocationChangeSubscriber;
import org.design.questions.cabbooking.approach2.cab.observer.CabStatusChangeEvent;
import org.design.questions.cabbooking.approach2.cab.observer.CabStatusChangeSubscriber;
import org.design.questions.cabbooking.approach2.common.models.Location;
import org.design.questions.cabbooking.approach2.common.exceptions.ResourceNotFoundException;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NearestCabSearchStrategy implements CabSearchStrategy,
        CabStatusChangeSubscriber, CabLocationChangeSubscriber {
    private final Map<String, Location> cabsLocation = new HashMap<>();

    public NearestCabSearchStrategy(List<Cab> initialCabs) {
        initialCabs.forEach(cab -> cabsLocation.put(cab.getRegistrationNumber(), cab.getLocation()));
    }

    @Override
    public void onEvent(CabLocationChangeEvent event) {
        String registrationNumber = event.cab().getRegistrationNumber();
        if (!cabsLocation.containsKey(registrationNumber)) {
            throw ResourceNotFoundException.forResource("Cab", "registration number", registrationNumber);
        }

        cabsLocation.put(registrationNumber, event.to());
    }

    @Override
    public void onEvent(CabStatusChangeEvent event) {
        System.out.println("CabStatusChangeEvent called: " + event);
        Cab cab = event.cab();
        switch (event.statusChangeType()) {
            case BOOKED -> cabsLocation.remove(cab.getRegistrationNumber());
            case FREED -> cabsLocation.put(cab.getRegistrationNumber(), cab.getLocation());
        }
    }

    @Override
    public List<String> searchCabs(Location from, int k) {
        return cabsLocation
                .entrySet()
                .stream()
                .sorted(Comparator.comparing( entry -> entry.getValue().distance(from)))
                .limit(k)
                .map(Map.Entry::getKey)
                .toList();
    }
}
