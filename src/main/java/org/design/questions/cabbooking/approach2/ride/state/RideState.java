package org.design.questions.cabbooking.approach2.ride.state;

import org.design.questions.cabbooking.approach2.ride.models.Ride;
import org.design.questions.cabbooking.approach2.ride.strategy.PaymentStrategy;

public interface RideState {
    void startRide(Ride ride);
    void receiveOtp(Ride ride, String otp);
    void endRide(Ride ride);
    void collectPayment(Ride ride, PaymentStrategy paymentStrategy);
    String getName();
}
