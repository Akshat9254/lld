package org.design.questions.cabbooking.approach2.cab;

import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.cab.observer.CabLocationChangeEvent;
import org.design.questions.cabbooking.approach2.cab.observer.CabLocationChangePublisher;
import org.design.questions.cabbooking.approach2.cab.observer.CabLocationChangeSubscriber;
import org.design.questions.cabbooking.approach2.cab.strategy.CabSearchStrategy;
import org.design.questions.cabbooking.approach2.common.models.Location;
import org.design.questions.cabbooking.approach2.common.exceptions.ResourceNotFoundException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class CabManager implements CabLocationChangePublisher {
    private final Map<String, Cab> cabs = new HashMap<>();
    private final CabSearchStrategy cabSearchStrategy;
    private final Set<CabLocationChangeSubscriber> cabLocationChangeSubscribers = new HashSet<>();

    public CabManager(CabSearchStrategy cabSearchStrategy) {
        this.cabSearchStrategy = cabSearchStrategy;
    }

    public void addCab(Cab cab) {
        System.out.println("Adding cab of type: " + cab.getType() + " with registrationNumber: " + cab.getRegistrationNumber());
        cabs.put(cab.getRegistrationNumber(), cab);
    }

    public List<Cab> searchByLocation(Location from, int k) {
        return cabSearchStrategy.searchCabs(from, k)
                .stream()
                .map(cabs::get)
                .filter(Objects::nonNull)
                .toList();
    }

    public void changeCabLocation(String cabNumber, Location newLocation) {
        if(!cabs.containsKey(cabNumber)) {
            throw ResourceNotFoundException.forResource("Cab", "registration number", cabNumber);
        }

        Cab cab = cabs.get(cabNumber);
        Location oldLocation = cab.getLocation();
        cab.setLocation(newLocation);
        publish(new CabLocationChangeEvent(cab, oldLocation, newLocation));
    }

    public Cab findByRegistrationNumber(String registrationNumber) {
        return cabs.get(registrationNumber);
    }

    @Override
    public void addSubscriber(CabLocationChangeSubscriber subscriber) {
        cabLocationChangeSubscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(CabLocationChangeSubscriber subscriber) {
        cabLocationChangeSubscribers.remove(subscriber);
    }

    @Override
    public void publish(CabLocationChangeEvent event) {
        cabLocationChangeSubscribers.forEach(subscriber -> subscriber.onEvent(event));
    }
}
