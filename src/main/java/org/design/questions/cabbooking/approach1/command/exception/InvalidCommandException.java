package org.design.questions.cabbooking.approach1.command.exception;

public class InvalidCommandException extends RuntimeException {
    public InvalidCommandException(String message) {
        super(message);
    }

    public static InvalidCommandException forName(String name) {
        return new InvalidCommandException(String.format("invalid command name: %s", name));
    }

    public static InvalidCommandException forInput(String input) {
        return new InvalidCommandException(String.format("invalid command: %s", input));
    }

    public static InvalidCommandException forParams() {
        return new InvalidCommandException("Invalid parameters");
    }
}
