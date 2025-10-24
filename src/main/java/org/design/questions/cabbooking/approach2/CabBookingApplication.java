package org.design.questions.cabbooking.approach2;

import org.design.questions.cabbooking.approach2.cab.CabManager;
import org.design.questions.cabbooking.approach2.cab.factory.CabFactory;
import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.cab.strategy.NearestCabSearchStrategy;
import org.design.questions.cabbooking.approach2.common.models.Location;
import org.design.questions.cabbooking.approach2.common.models.User;
import org.design.questions.cabbooking.approach2.ride.RideManager;
import org.design.questions.cabbooking.approach2.ride.lock.InMemoryLockProvider;
import org.design.questions.cabbooking.approach2.ride.models.Ride;
import org.design.questions.cabbooking.approach2.ride.models.RideRequest;
import org.design.questions.cabbooking.approach2.ride.strategy.UpiPaymentStrategy;

import java.math.BigDecimal;
import java.util.List;

public class CabBookingApplication {
    public static void main(String[] args) throws InterruptedException {
        User user = new User("John");

        CabFactory cabFactory = CabFactory.getInstance();
        List<Cab> cabsWithDriver = cabFactory.createCabsWithDriver();

        NearestCabSearchStrategy nearestCabSearchStrategy = new NearestCabSearchStrategy(cabsWithDriver);

        CabManager cabManager = new CabManager(nearestCabSearchStrategy);
        RideManager rideManager = new RideManager(new InMemoryLockProvider(), cabManager);
        cabsWithDriver.forEach(cabManager::addCab);
        cabManager.addSubscriber(nearestCabSearchStrategy);
        rideManager.addSubscriber(nearestCabSearchStrategy);

        Location userFromLocation = new Location(BigDecimal.valueOf(0), BigDecimal.valueOf(0));
        Location userToLocation = new Location(BigDecimal.valueOf(100), BigDecimal.valueOf(100));

        List<Cab> cabs = cabManager.searchByLocation(userFromLocation, 3);
        cabs.forEach(System.out::println);

        Cab cab = cabs.getFirst();

        RideRequest rideRequest = new RideRequest(user, cab.getRegistrationNumber(), userFromLocation, userToLocation);
        Ride ride = rideManager.createRide(rideRequest);

        String correctOtp = ride.getOtp();
        String rideId = ride.getId();

        System.out.println(ride.getStatus());

        rideManager.startRide(rideId);
        System.out.println(ride.getStatus());

        rideManager.receiveOtp(rideId, correctOtp);
        System.out.println(ride.getStatus());

        rideManager.endRide(rideId);
        System.out.println(ride.getStatus());

        rideManager.completePayment(rideId, new UpiPaymentStrategy());
        System.out.println(ride.getStatus());

        cabManager.searchByLocation(userFromLocation, 5).forEach(System.out::println);

        Thread t1 = new Thread(() -> {
            Ride r1 = rideManager.createRide(rideRequest);
            if (r1 != null) {
                System.out.println("Ride created for user1");
            }
        }, "User-1");

        Thread t2 = new Thread(() -> {
            Ride r1 = rideManager.createRide(rideRequest);
            if (r1 != null) {
                System.out.println("Ride created for user2");
            }
        }, "User-2");

        t1.start(); t2.start();
        t1.join(); t2.join();
    }
}
