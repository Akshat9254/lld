package org.design.questions.cabbooking.approach2.ride;

import org.design.questions.cabbooking.approach2.cab.CabManager;
import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.cab.models.CabStatusChangeType;
import org.design.questions.cabbooking.approach2.cab.observer.CabStatusChangeEvent;
import org.design.questions.cabbooking.approach2.cab.observer.CabStatusChangePublisher;
import org.design.questions.cabbooking.approach2.cab.observer.CabStatusChangeSubscriber;
import org.design.questions.cabbooking.approach2.common.exceptions.ResourceNotFoundException;
import org.design.questions.cabbooking.approach2.ride.lock.LockProvider;
import org.design.questions.cabbooking.approach2.ride.models.Ride;
import org.design.questions.cabbooking.approach2.ride.models.RideRequest;
import org.design.questions.cabbooking.approach2.ride.strategy.PaymentStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class RideManager implements CabStatusChangePublisher {
    private static int rideNumber = 1;
    private final Map<String, Ride> rides = new HashMap<>();
    private final Map<String, List<Ride>> userRides = new HashMap<>();
    private final LockProvider lockProvider;
    private final CabManager cabManager;
    private final Random random = new Random();
    private final Set<CabStatusChangeSubscriber> cabStatusChangeSubscribers = new HashSet<>();

    public RideManager(LockProvider lockProvider, CabManager cabManager) {
        this.lockProvider = lockProvider;
        this.cabManager = cabManager;
    }

    public Ride createRide(RideRequest request) {
        if (!lockProvider.acquireLock(request.cabNumber())) {
            return null;
        }

        System.out.println("Lock acquired for thread: " + Thread.currentThread().getName());

        try {
            Cab cab = cabManager.findByRegistrationNumber(request.cabNumber());
            if (cab == null || !cab.isAvailable()) {
                return null;
            }

            String otp = String.valueOf(random.nextInt(1_000, 100_000));
            String id = String.valueOf(rideNumber++);
            Ride ride = Ride.of(id, otp, request, cab);
            rides.put(ride.getId(), ride);
            userRides.computeIfAbsent(ride.getId(), _ -> new ArrayList<>())
                    .add(ride);

            publish(new CabStatusChangeEvent(cab, CabStatusChangeType.BOOKED));
            return ride;
        } finally {
            lockProvider.releaseLock(request.cabNumber());
        }
    }

    public void startRide(String rideId) {
        Ride ride = findRide(rideId);
        ride.getState().startRide(ride);
    }

    public void receiveOtp(String rideId, String otp) {
        Ride ride = findRide(rideId);
        ride.getState().receiveOtp(ride, otp);
    }

    public void endRide(String rideId) {
        Ride ride = findRide(rideId);
        ride.getState().endRide(ride);

        publish(new CabStatusChangeEvent(ride.getCab(), CabStatusChangeType.FREED));
        ride.getCab().setAvailable(true);
        cabManager.changeCabLocation(ride.getCab().getRegistrationNumber(), ride.getTo());
    }

    public void completePayment(String rideId, PaymentStrategy paymentStrategy) {
        Ride ride = findRide(rideId);
        ride.getState().collectPayment(ride, paymentStrategy);
    }

    private Ride findRide(String rideId) {
        if(!rides.containsKey(rideId)) {
            throw ResourceNotFoundException.forResource("Ride", "id", rideId);
        }

        return rides.get(rideId);
    }

    @Override
    public void addSubscriber(CabStatusChangeSubscriber subscriber) {
        cabStatusChangeSubscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(CabStatusChangeSubscriber subscriber) {
        cabStatusChangeSubscribers.remove(subscriber);
    }

    @Override
    public void publish(CabStatusChangeEvent event) {
        cabStatusChangeSubscribers.forEach(subscriber -> subscriber.onEvent(event));
    }
}
