package org.design.questions.parkinglot.approach1.utils;

import java.time.LocalDateTime;

public class ConsoleBasedLogger implements Logger {
    private final String className;

    public ConsoleBasedLogger(String className) {
        this.className = className;
    }

    @Override
    public void trace(String message) {
        System.out.println(getFormattedMessage(message, LogLevel.TRACE));
    }

    @Override
    public void debug(String message) {
        System.out.println(getFormattedMessage(message, LogLevel.DEBUG));
    }

    @Override
    public void info(String message) {
        System.out.println(getFormattedMessage(message, LogLevel.INFO));
    }

    @Override
    public void warn(String message) {
        System.out.println(getFormattedMessage(message, LogLevel.WARN));
    }

    @Override
    public void error(String message) {
        System.err.println(getFormattedMessage(message, LogLevel.ERROR));
    }

    private String getFormattedMessage(String message, LogLevel level) {
        return LocalDateTime.now() + " - " + "[" + level.name() + "]" + " - " + className + ": " + message;
    }
}
