package org.design.questions.cabbooking.approach1.command;

import org.design.questions.cabbooking.approach1.command.exception.InvalidCommandException;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public abstract class Command {
    protected final CommandType type;
    protected final List<String> params;

    public Command(String input) {
        List<String> tokens = Arrays.stream(input.split(" "))
                .map(String::trim)
                .filter(Predicate.not(String::isBlank))
                .toList();

        if(tokens.isEmpty()) {
            throw InvalidCommandException.forInput(input);
        }

        this.type = CommandType.getType(tokens.getFirst());
        this.params = tokens.subList(1, tokens.size());
    }

    public abstract void execute();
}
