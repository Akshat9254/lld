package org.design.questions.cabbooking.approach2.ride.models;

import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.common.models.Location;
import org.design.questions.cabbooking.approach2.common.models.User;
import org.design.questions.cabbooking.approach2.ride.state.CreatedState;
import org.design.questions.cabbooking.approach2.ride.state.RideState;

import java.math.BigDecimal;

public class Ride {
    private final String id;
    private final User user;
    private final Cab cab;
    private final Location from;
    private final Location to;
    private final String otp;
    private Payment payment;
    private RideState state;

    public Ride(String id, User user, Cab cab, Location from, Location to, String otp) {
        this.id = id;
        this.user = user;
        this.cab = cab;
        this.from = from;
        this.to = to;
        this.otp = otp;
        this.state = new CreatedState();
    }

    public static Ride of(String id, String otp, RideRequest request, Cab cab) {
        return new Ride(id, request.user(), cab, request.from(), request.to(), otp);
    }

    public BigDecimal getDistance() {
        return from.distance(to);
    }

    public String getStatus() {
        return state.getName();
    }

    public String getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Cab getCab() {
        return cab;
    }

    public Location getFrom() {
        return from;
    }

    public Location getTo() {
        return to;
    }

    public String getOtp() {
        return otp;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public RideState getState() {
        return state;
    }

    public void setState(RideState state) {
        this.state = state;
    }
}
