package org.design.questions.doctorappointment.approach1.entity;

import java.util.ArrayDeque;
import java.util.Optional;
import java.util.Queue;

public class Appointment {
    private final String id;
    private final Slot slot;
    private final Doctor doctor;
    private final Patient patient;
    private final Queue<Appointment> waitingList;
    private AppointmentStatus status;

    public Appointment(String id, Slot slot, Doctor doctor, Patient patient, AppointmentStatus status) {
        this.id = id;
        this.slot = slot;
        this.doctor = doctor;
        this.patient = patient;
        this.waitingList = new ArrayDeque<>();
        this.status = status;
    }

    public Appointment(String id, Slot slot, Doctor doctor, Patient patient) {
        this(id, slot, doctor, patient, AppointmentStatus.NEW);
    }

    public String getId() {
        return id;
    }

    public Slot getSlot() {
        return slot;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public Queue<Appointment> getWaitingList() {
        return waitingList;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public void queueAppointment(Appointment appointment) {
        waitingList.add(appointment);
    }

    public Appointment removeFirstQueuedAppointment() {
        return waitingList.poll();
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id='" + id + '\'' +
                ", slot=" + slot +
                ", doctor=" + doctor +
                ", patient=" + patient +
                ", status=" + status +
                '}';
    }
}
