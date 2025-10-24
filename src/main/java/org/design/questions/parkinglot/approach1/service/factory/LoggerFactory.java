package org.design.questions.parkinglot.approach1.service.factory;

import org.design.questions.parkinglot.approach1.utils.ConsoleBasedLogger;
import org.design.questions.parkinglot.approach1.utils.Logger;

public class LoggerFactory {
    private LoggerFactory() {}

    public static Logger getLogger(Class<?> clzz) {
        return new ConsoleBasedLogger(clzz.getSimpleName());
    }
}
