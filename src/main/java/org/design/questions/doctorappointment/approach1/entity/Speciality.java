package org.design.questions.doctorappointment.approach1.entity;

public enum Speciality {
    CARDIOLOGIST,
    DERMATOLOGIST,
    ORTHOPEDIC,
    GENERAL_PHYSICIAN
    ;

    public static  Speciality fromString(String str) {
        return Speciality.valueOf(str.toLowerCase().replace(" ", "_"));
    }
}
