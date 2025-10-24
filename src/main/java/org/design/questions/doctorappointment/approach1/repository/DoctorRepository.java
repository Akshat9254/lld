package org.design.questions.doctorappointment.approach1.repository;

import org.design.questions.doctorappointment.approach1.entity.Doctor;
import org.design.questions.doctorappointment.approach1.entity.Speciality;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DoctorRepository {
    private DoctorRepository() {}

    private static class DoctorRepositoryHolder {
        private static final DoctorRepository INSTANCE = new DoctorRepository();

        static {
            doctors = new HashMap<>();
        }
    }

    public static DoctorRepository getInstance() {
        return DoctorRepositoryHolder.INSTANCE;
    }

    private static Map<String, Doctor> doctors;

    public void save(Doctor doctor) {
        doctors.put(doctor.getName(), doctor);
    }

    public boolean existsByName(String name) {
        return doctors.containsKey(name);
    }

    public Optional<Doctor> findByName(String name) {
        if(!existsByName(name)) {
            return Optional.empty();
        }

        return Optional.of(doctors.get(name));
    }

    public List<Doctor> findBySpeciality(Speciality speciality) {
        return doctors.values()
                .stream()
                .filter(doctor -> doctor.getSpeciality().equals(speciality))
                .toList();
    }

    public List<Doctor> findAll() {
        return doctors.values().stream().toList();
    }
}
