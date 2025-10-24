package org.design.questions.doctorappointment.approach1.exception;

public class AppointmentBusinessException extends RuntimeException {
    public AppointmentBusinessException(String message) {
        super(message);
    }

    public static AppointmentBusinessException forAlreadyCancelled(String appointmentId) {
        return new AppointmentBusinessException("appointment already cancelled for id: " + appointmentId);
    }
}
