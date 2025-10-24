package org.design.questions.cabbooking.approach2.ride.state;

import org.design.questions.cabbooking.approach2.ride.InvalidOtpException;
import org.design.questions.cabbooking.approach2.ride.models.Ride;
import org.design.questions.cabbooking.approach2.ride.strategy.PaymentStrategy;

public class ReceiveOtpState implements RideState {
    @Override
    public void startRide(Ride ride) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void receiveOtp(Ride ride, String otp) {
        if(!ride.getOtp().equals(otp)) {
            throw new InvalidOtpException("Incorrect otp");
        }

        ride.setState(new RunningState());
    }

    @Override
    public void endRide(Ride ride) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void collectPayment(Ride ride, PaymentStrategy paymentStrategy) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String getName() {
        return "RECEIVE_OTP";
    }
}
