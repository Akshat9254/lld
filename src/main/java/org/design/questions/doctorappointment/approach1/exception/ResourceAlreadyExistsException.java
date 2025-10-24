package org.design.questions.doctorappointment.approach1.exception;

public class ResourceAlreadyExistsException extends RuntimeException {
    public ResourceAlreadyExistsException(String message) {
        super(message);
    }

    public ResourceAlreadyExistsException(String resource, String field, Object value) {
        this(String.format("%s already exists with %s: %s", resource, field, value));
    }
}
