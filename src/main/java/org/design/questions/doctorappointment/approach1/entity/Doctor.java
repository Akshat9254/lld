package org.design.questions.doctorappointment.approach1.entity;

import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private static final String PREFIX = "Dr.";
    private final String name;
    private final Speciality speciality;
    private final List<Slot> availableSlots;
    private final List<Appointment> appointments;

    public Doctor(String name, Speciality speciality) {
        this.name = name;
        this.speciality = speciality;
        this.availableSlots = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }

    public String getName() {
        return PREFIX + name;
    }

    public Speciality getSpeciality() {
        return speciality;
    }

    public void addSlot(Slot slot) {
        availableSlots.add(slot);
    }

    public void removeSlot(Slot slot) {
        availableSlots.remove(slot);
    }

    public boolean containsSlot(Slot slot) {
        return availableSlots.contains(slot);
    }

    public List<Slot> getAvailableSlots() {
        return availableSlots;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public void removeAppointment(Appointment appointment) {
        appointments.remove(appointment);
    }
}
