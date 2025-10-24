package org.design.questions.doctorappointment.approach1.repository;

import org.design.questions.doctorappointment.approach1.entity.Patient;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PatientRepository {
    private PatientRepository() {}

    private static class PatientRepositoryHolder {
        private static final PatientRepository INSTANCE = new PatientRepository();
        static {
            patientMap = new HashMap<>();
        }
    }

    public static PatientRepository getInstance() {
        return PatientRepositoryHolder.INSTANCE;
    }

    private static Map<String, Patient> patientMap;

    public void save(Patient patient) {
        patientMap.put(patient.getName(), patient);
    }

    public boolean existsByName(String name) {
        return patientMap.containsKey(name);
    }

    public Optional<Patient> findByName(String name) {
        if(!existsByName(name)) {
            return Optional.empty();
        }

        return Optional.of(patientMap.get(name));
    }
}
