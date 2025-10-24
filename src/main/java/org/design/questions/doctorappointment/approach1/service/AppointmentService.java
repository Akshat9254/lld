package org.design.questions.doctorappointment.approach1.service;

import org.design.questions.doctorappointment.approach1.entity.*;
import org.design.questions.doctorappointment.approach1.exception.AppointmentBusinessException;
import org.design.questions.doctorappointment.approach1.exception.ResourceNotFoundException;
import org.design.questions.doctorappointment.approach1.exception.SlotAlreadyBookedException;
import org.design.questions.doctorappointment.approach1.repository.AppointmentRepository;
import org.design.questions.doctorappointment.approach1.util.IdGenerator;

import java.time.LocalTime;

public class AppointmentService {
    private static final int APPOINTMENT_DURATION_IN_MINUTES = 30;
    private final AppointmentRepository appointmentRepository;
    private final IdGenerator idGenerator;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            IdGenerator idGenerator,
            PatientService patientService,
            DoctorService doctorService) {
        this.appointmentRepository = appointmentRepository;
        this.idGenerator = idGenerator;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    public Appointment bookAppointment(String patientName, String doctorName, LocalTime startTime) {
        if(!patientService.doesPatientExistsWithName(patientName)) {
            patientService.registerPatient(patientName);
        }

        if(patientService.isSlotBookedForPatient(patientName, startTime)) {
            throw new SlotAlreadyBookedException(patientName, startTime);
        }

        String appointmentId = idGenerator.generateId();
        Patient patient = patientService.findByName(patientName);
        Doctor doctor = doctorService.findByName(doctorName);

        LocalTime endTime = startTime.plusMinutes(APPOINTMENT_DURATION_IN_MINUTES);
        Slot appointmentSlot = new Slot(startTime, endTime, doctor);
        Appointment appointment = new Appointment(appointmentId, appointmentSlot, doctor, patient);

        if(doctorService.isSlotBookedForDoctor(doctorName, startTime)) {
            appointment.setStatus(AppointmentStatus.QUEUED);
            Appointment bookedAppointment = doctorService.getAppointment(doctorName, startTime);
            bookedAppointment.queueAppointment(appointment);
            appointmentRepository.save(appointment);
            return appointment;
        }

        patient.addAppointment(appointment);
        doctor.addAppointment(appointment);
        doctor.removeSlot(appointmentSlot);

        appointment.setStatus(AppointmentStatus.CONFIRMED);
        appointmentRepository.save(appointment);
        return appointment;
    }

    public void cancelAppointment(String appointmentId) {
        Appointment appointment = findById(appointmentId);
        if(!appointment.getStatus().equals(AppointmentStatus.CONFIRMED)) {
            throw AppointmentBusinessException.forAlreadyCancelled(appointmentId);
        }
        appointment.getPatient().removeAppointment(appointment);

        Appointment queuedAppointment = appointment.removeFirstQueuedAppointment();
        if(canBookForWaitingPatient(queuedAppointment)) {
            Patient queuedAppointmentPatient = queuedAppointment.getPatient();
            queuedAppointment.setStatus(AppointmentStatus.CONFIRMED);
            queuedAppointmentPatient.addAppointment(queuedAppointment);
        } else {
            Doctor doctor = appointment.getDoctor();
            doctor.removeAppointment(appointment);
            doctor.addSlot(appointment.getSlot());
            appointment.setStatus(AppointmentStatus.CANCELLED);
        }
    }

    private boolean canBookForWaitingPatient(Appointment queuedAppointment) {
        return queuedAppointment != null &&
                !patientService.isSlotBookedForPatient(
                        queuedAppointment.getPatient().getName(),
                        queuedAppointment.getSlot().from()
                );
    }

    public Appointment findById(String appointmentId) {
        return appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("appointment", "id", appointmentId));
    }
}
