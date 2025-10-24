package org.design.questions.doctorappointment.approach1.repository;

import org.design.questions.doctorappointment.approach1.entity.Appointment;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AppointmentRepository {
    private AppointmentRepository() {}

    private static class AppointmentRepositoryHolder {
        private static final AppointmentRepository INSTANCE = new AppointmentRepository();

        static {
            appointmentMap = new HashMap<>();
        }
    }

    public static AppointmentRepository getInstance() {
        return AppointmentRepositoryHolder.INSTANCE;
    }

    private static Map<String, Appointment> appointmentMap;

    public void save(Appointment appointment) {
        appointmentMap.put(appointment.getId(), appointment);
    }

    public boolean existsById(String id) {
        return appointmentMap.containsKey(id);
    }

    public Optional<Appointment> findById(String id) {
        if(!existsById(id)) {
            return Optional.empty();
        }

        return Optional.of(appointmentMap.get(id));
    }
}
