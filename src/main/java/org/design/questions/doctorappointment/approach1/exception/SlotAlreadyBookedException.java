package org.design.questions.doctorappointment.approach1.exception;

import java.time.LocalTime;

public class SlotAlreadyBookedException extends RuntimeException {
    public SlotAlreadyBookedException(String message) {
        super(message);
    }

    public SlotAlreadyBookedException(String name, LocalTime time) {
        this(String.format("slot already booked for %s with time: %s", name, time));
    }
}
