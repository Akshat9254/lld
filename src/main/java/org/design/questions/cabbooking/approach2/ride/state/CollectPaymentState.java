package org.design.questions.cabbooking.approach2.ride.state;

import org.design.questions.cabbooking.approach2.ride.models.Payment;
import org.design.questions.cabbooking.approach2.ride.models.Ride;
import org.design.questions.cabbooking.approach2.ride.strategy.PaymentStrategy;

import java.math.BigDecimal;

public class CollectPaymentState implements RideState {
    private static int id = 1;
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
        throw new UnsupportedOperationException();
    }

    @Override
    public void collectPayment(Ride ride, PaymentStrategy paymentStrategy) {
        BigDecimal distance = ride.getDistance();
        BigDecimal amount = ride.getCab().getPerKmFare().multiply(distance);
        Payment payment = new Payment(String.valueOf(id++), amount, ride, paymentStrategy);
        ride.setPayment(payment);

        payment.pay();

        ride.setState(new CompletedState());
    }

    @Override
    public String getName() {
        return "COLLECT_PAYMENT";
    }
}
