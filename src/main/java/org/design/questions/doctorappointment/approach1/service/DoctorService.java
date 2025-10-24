package org.design.questions.doctorappointment.approach1.service;

import org.design.questions.doctorappointment.approach1.entity.Appointment;
import org.design.questions.doctorappointment.approach1.entity.Doctor;
import org.design.questions.doctorappointment.approach1.entity.Slot;
import org.design.questions.doctorappointment.approach1.entity.Speciality;
import org.design.questions.doctorappointment.approach1.exception.ResourceAlreadyExistsException;
import org.design.questions.doctorappointment.approach1.exception.ResourceNotFoundException;
import org.design.questions.doctorappointment.approach1.repository.DoctorRepository;
import org.design.questions.doctorappointment.approach1.strategy.SlotRankingStrategy;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final SlotRankingStrategy slotRankingStrategy;

    public DoctorService(DoctorRepository doctorRepository, SlotRankingStrategy slotRankingStrategy) {
        this.doctorRepository = doctorRepository;
        this.slotRankingStrategy = slotRankingStrategy;
    }

    public Doctor registerDoctor(String name, Speciality speciality) {
        if(doctorRepository.existsByName(name)) {
            throw new ResourceAlreadyExistsException("doctor", "name", name);
        }

        Doctor doctor = new Doctor(name, speciality);
        doctorRepository.save(doctor);
        return doctor;
    }

    public void addAvailability(String doctorName, List<Slot> slots) {
        Doctor doctor = doctorRepository.findByName(doctorName)
                .orElseThrow(() -> new ResourceNotFoundException("doctor", "name", doctorName));

        slots.stream()
                .filter(slot -> Duration.between(slot.from(), slot.to()).equals(Duration.ofMinutes(30)))
                .filter(Predicate.not(doctor::containsSlot))
                .forEach(doctor::addSlot);
    }

    public List<Slot> showByAvailability(Speciality speciality) {
        List<Doctor> bySpeciality = doctorRepository.findBySpeciality(speciality);
        List<Slot> availableSlots = bySpeciality.stream()
                .flatMap(doctor -> doctor.getAvailableSlots().stream())
                .toList();
        return slotRankingStrategy.rankSlots(availableSlots);
    }

    public boolean isSlotBookedForDoctor(String doctorName, LocalTime slotStartTime) {
        Doctor doctor = findByName(doctorName);
        return doctor.getAppointments()
                .stream()
                .map(Appointment::getSlot)
                .anyMatch(slot -> slot.from().equals(slotStartTime));
    }

    public List<Appointment> getAllAppointments(String doctorName) {
        Doctor doctor = findByName(doctorName);
        return doctor.getAppointments();
    }

    public List<Doctor> getTrendingDoctors() {
        return doctorRepository.findAll()
                .stream()
                .sorted(Comparator.comparingInt((Doctor doctor) -> doctor.getAppointments().size()).reversed())
                .toList();
    }

    public Appointment getAppointment(String doctorName, LocalTime slotStartTime) {
        Doctor doctor = findByName(doctorName);
        return doctor.getAppointments()
                .stream()
                .filter(appointment -> appointment.getSlot().from().equals(slotStartTime))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("slot", "startTime", slotStartTime));
    }

    public Doctor findByName(String doctorName) {
        return doctorRepository.findByName(doctorName)
                .orElseThrow(() -> new ResourceNotFoundException("doctor", "name", doctorName));
    }
}
