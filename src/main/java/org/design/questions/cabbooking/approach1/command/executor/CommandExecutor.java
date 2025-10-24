package org.design.questions.cabbooking.approach1.command.executor;

import org.design.questions.cabbooking.approach1.command.Command;
import org.design.questions.cabbooking.approach1.command.exception.InvalidCommandException;

public abstract class CommandExecutor {
    protected abstract boolean isParamsValid();
    protected abstract void processCommand(Command command);

    public void process(Command command) {
        if(!isParamsValid()) {
            throw InvalidCommandException.forParams();
        }

        processCommand(command);
    }
}
