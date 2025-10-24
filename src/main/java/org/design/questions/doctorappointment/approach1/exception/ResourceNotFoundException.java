package org.design.questions.doctorappointment.approach1.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resource, String field, Object value) {
        this(String.format("%s does not exists with %s: %s", resource, field, value));
    }
}
