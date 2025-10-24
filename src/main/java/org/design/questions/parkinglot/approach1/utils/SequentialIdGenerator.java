package org.design.questions.parkinglot.approach1.utils;

import java.math.BigInteger;

public class SequentialIdGenerator implements IdGenerator {
    private BigInteger nextId = BigInteger.ONE;

    @Override
    public String id() {
        String nextIdString = nextId.toString();
        nextId = nextId.add(BigInteger.ONE);
        return nextIdString;
    }
}
