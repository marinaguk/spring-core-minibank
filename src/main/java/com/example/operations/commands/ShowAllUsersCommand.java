package com.example.operations.commands;

import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import com.example.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class ShowAllUsersCommand implements OperationCommand {

    ConsoleOperationType consoleOperationType =  ConsoleOperationType.SHOW_ALL_USERS;
    private final UserService userService;

    public ShowAllUsersCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println(userService.showAllUsers());
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return consoleOperationType;
    }
}
