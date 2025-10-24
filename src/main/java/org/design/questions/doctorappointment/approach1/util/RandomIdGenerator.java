package org.design.questions.doctorappointment.approach1.util;

import java.security.SecureRandom;

public class RandomIdGenerator implements IdGenerator {
    private final SecureRandom secureRandom;

    public RandomIdGenerator() {
        secureRandom = new SecureRandom();
    }
    @Override
    public String generateId() {
        int randomInt = 1000 + secureRandom.nextInt(9000);
        return Integer.toString(randomInt);
    }
}
