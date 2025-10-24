package org.design.questions.doctorappointment.approach1.entity;

import java.time.LocalTime;

public record Slot(LocalTime from, LocalTime to, Doctor doctor) {
    @Override
    public String toString() {
        return doctor.getName() + ": " + from + " - " + to;
    }
}
