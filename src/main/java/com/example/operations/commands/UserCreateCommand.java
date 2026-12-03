package com.example.operations.commands;

import com.example.console.ConsoleInput;
import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import com.example.user.User;
import com.example.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class UserCreateCommand implements OperationCommand {

    private final ConsoleOperationType consoleOperationType = ConsoleOperationType.USER_CREATE;
    private final ConsoleInput consoleInput;
    private final UserService userService;

    public UserCreateCommand(ConsoleInput consoleInput, UserService userService) {
        this.consoleInput = consoleInput;
        this.userService = userService;
    }

    @Override
    public void execute() {
        String login = consoleInput.askLogin();
        User user = userService.createUser(login);
        System.out.println("User created successfully:\n" + user.toString());
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return consoleOperationType;
    }
}
