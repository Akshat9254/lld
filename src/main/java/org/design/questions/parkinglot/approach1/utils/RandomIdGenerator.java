package org.design.questions.parkinglot.approach1.utils;

import java.util.UUID;

public class RandomIdGenerator implements IdGenerator {
    @Override
    public String id() {
        return UUID.randomUUID().toString();
    }
}
