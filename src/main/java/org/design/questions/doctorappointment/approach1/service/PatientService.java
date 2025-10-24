package org.design.questions.doctorappointment.approach1.service;

import org.design.questions.doctorappointment.approach1.entity.Appointment;
import org.design.questions.doctorappointment.approach1.entity.Patient;
import org.design.questions.doctorappointment.approach1.exception.ResourceNotFoundException;
import org.design.questions.doctorappointment.approach1.repository.PatientRepository;

import java.time.LocalTime;
import java.util.List;

public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient registerPatient(String name) {
        Patient patient = new Patient(name);
        patientRepository.save(patient);
        return patient;
    }

    public boolean doesPatientExistsWithName(String name) {
        return patientRepository.existsByName(name);
    }

    public boolean isSlotBookedForPatient(String patientName, LocalTime slotStartTime) {
        Patient patient = patientRepository.findByName(patientName)
                .orElseThrow(() -> new ResourceNotFoundException("patient", "name", patientName));
        return patient.getAppointments()
                .stream()
                .map(Appointment::getSlot)
                .anyMatch(slot -> slot.from().equals(slotStartTime));
    }

    public List<Appointment> getAllAppointments(String patientName) {
        Patient patient = findByName(patientName);
        return patient.getAppointments();
    }

    public Patient findByName(String patientName) {
        return patientRepository.findByName(patientName)
                .orElseThrow(() -> new ResourceNotFoundException("patient", "name", patientName));
    }
}
