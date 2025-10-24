package org.design.questions.cabbooking.approach2.common.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException forResource(String resource, String field, Object value) {
        return new ResourceNotFoundException(String.format("%s not found with %s: %s", resource, field, value));
    }
}
