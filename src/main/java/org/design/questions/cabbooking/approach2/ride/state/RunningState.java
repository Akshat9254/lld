package org.design.questions.cabbooking.approach2.ride.state;

import org.design.questions.cabbooking.approach2.ride.models.Ride;
import org.design.questions.cabbooking.approach2.ride.strategy.PaymentStrategy;

public class RunningState implements RideState {
    @Override
    public void startRide(Ride ride) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void receiveOtp(Ride ride, String otp) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void endRide(Ride ride) {
        ride.setState(new CollectPaymentState());
    }

    @Override
    public void collectPayment(Ride ride, PaymentStrategy paymentStrategy) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String getName() {
        return "RUNNING";
    }
}
