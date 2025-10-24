package org.design.questions.doctorappointment.approach1;

import org.design.questions.doctorappointment.approach1.entity.Appointment;
import org.design.questions.doctorappointment.approach1.entity.Doctor;
import org.design.questions.doctorappointment.approach1.entity.Slot;
import org.design.questions.doctorappointment.approach1.entity.Speciality;
import org.design.questions.doctorappointment.approach1.repository.AppointmentRepository;
import org.design.questions.doctorappointment.approach1.repository.DoctorRepository;
import org.design.questions.doctorappointment.approach1.repository.PatientRepository;
import org.design.questions.doctorappointment.approach1.service.AppointmentService;
import org.design.questions.doctorappointment.approach1.service.DoctorService;
import org.design.questions.doctorappointment.approach1.service.PatientService;
import org.design.questions.doctorappointment.approach1.strategy.SlotRankingStrategy;
import org.design.questions.doctorappointment.approach1.strategy.StartTimeSlotRankingStrategy;
import org.design.questions.doctorappointment.approach1.util.IdGenerator;
import org.design.questions.doctorappointment.approach1.util.RandomIdGenerator;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DoctorAppointmentBookingApplication {
    public static void main(String[] args) {
        SlotRankingStrategy slotRankingStrategy = new StartTimeSlotRankingStrategy();
        IdGenerator idGenerator = new RandomIdGenerator();
        DoctorRepository doctorRepository = DoctorRepository.getInstance();
        PatientRepository patientRepository = PatientRepository.getInstance();
        AppointmentRepository appointmentRepository = AppointmentRepository.getInstance();

        DoctorService doctorService = new DoctorService(doctorRepository, slotRankingStrategy);
        PatientService patientService = new PatientService(patientRepository);
        AppointmentService appointmentService = new AppointmentService(appointmentRepository, idGenerator,
                patientService, doctorService);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm");

        Doctor curiousDoctor = doctorService.registerDoctor("Curious", Speciality.CARDIOLOGIST);
        doctorService.addAvailability(curiousDoctor.getName(),
                List.of(
                        new Slot(LocalTime.parse("9:30", formatter), LocalTime.parse("10:30", formatter), curiousDoctor)
                )
        );

        doctorService.addAvailability(curiousDoctor.getName(),
                List.of(
                        new Slot(LocalTime.parse("9:30", formatter), LocalTime.parse("10:00", formatter), curiousDoctor),
                        new Slot(LocalTime.parse("12:30", formatter), LocalTime.parse("13:00", formatter), curiousDoctor),
                        new Slot(LocalTime.parse("16:00", formatter), LocalTime.parse("16:30", formatter), curiousDoctor)
                )
        );

        Doctor dreadfulDoctor = doctorService.registerDoctor("Dreadful", Speciality.DERMATOLOGIST);
        doctorService.addAvailability(dreadfulDoctor.getName(),
                List.of(
                        new Slot(LocalTime.parse("9:30", formatter), LocalTime.parse("10:00", formatter), dreadfulDoctor),
                        new Slot(LocalTime.parse("12:30", formatter), LocalTime.parse("13:00", formatter), dreadfulDoctor),
                        new Slot(LocalTime.parse("16:00", formatter), LocalTime.parse("16:30", formatter), dreadfulDoctor)
                )
        );

        doctorService.showByAvailability(Speciality.CARDIOLOGIST)
                .forEach(System.out::println);

        System.out.println("===========================================================");

        Appointment bookedAppointment = appointmentService.bookAppointment("PatientA", curiousDoctor.getName(), LocalTime.parse("12:30", formatter));
        System.out.println("appointment booked with id: " + bookedAppointment.getId());

        System.out.println(curiousDoctor.getName() + "'s Appointments");
        doctorService.getAllAppointments(curiousDoctor.getName())
                        .forEach(System.out::println);

        System.out.println("PatientA's Appointments");
        patientService.getAllAppointments("PatientA")
                .forEach(System.out::println);

        doctorService.showByAvailability(Speciality.CARDIOLOGIST)
                .forEach(System.out::println);

        System.out.println("===========================================================");

        appointmentService.cancelAppointment(bookedAppointment.getId());

        doctorService.showByAvailability(Speciality.CARDIOLOGIST)
                .forEach(System.out::println);

        System.out.println("===========================================================");

        appointmentService.bookAppointment("PatientB", curiousDoctor.getName(), LocalTime.parse("12:30", formatter));

        Doctor daringDoctor = doctorService.registerDoctor("Daring", Speciality.DERMATOLOGIST);
        doctorService.addAvailability(daringDoctor.getName(),
                List.of(
                        new Slot(LocalTime.parse("11:30", formatter), LocalTime.parse("12:00", formatter), daringDoctor),
                        new Slot(LocalTime.parse("14:00", formatter), LocalTime.parse("14:30", formatter), daringDoctor)
                )
        );

        doctorService.showByAvailability(Speciality.DERMATOLOGIST)
                .forEach(System.out::println);

        System.out.println("===========================================================");

        System.out.println("Trending Doctors");
        doctorService.getTrendingDoctors()
                .stream()
                .map(doctor -> doctor.getName() + " with " + doctor.getAppointments().size() + " appointments")
                .forEach(System.out::println);
    }
}
