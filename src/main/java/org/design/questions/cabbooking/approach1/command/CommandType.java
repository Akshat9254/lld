package org.design.questions.cabbooking.approach1.command;

import org.design.questions.cabbooking.approach1.command.exception.InvalidCommandException;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum CommandType {
    REGISTER_CAB("register-cab"),
    REGISTER_RIDER("register-rider"),
    BOOK("book")
    ;

    private final String name;
    private static final Map<String, CommandType> commandTypes;

    static {
        commandTypes = Arrays.stream(CommandType.values())
                .collect(Collectors.toMap(CommandType::getName, Function.identity()));
    }

    public String getName() {
        return name;
    }

    CommandType(String name) {
        this.name = name;
    }

    public static CommandType getType(String name) {
        if(!commandTypes.containsKey(name)) {
            throw InvalidCommandException.forName(name);
        }
        return commandTypes.get(name);
    }
}
