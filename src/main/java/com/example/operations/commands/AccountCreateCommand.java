package com.example.operations.commands;

import com.example.account.Account;
import com.example.console.ConsoleInput;
import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import com.example.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class AccountCreateCommand implements OperationCommand {

    private final ConsoleOperationType consoleOperationType = ConsoleOperationType.ACCOUNT_CREATE;
    private final UserService userService;
    private final ConsoleInput consoleInput;

    public AccountCreateCommand(ConsoleInput consoleInput, UserService userService) {
        this.consoleInput = consoleInput;
        this.userService = userService;
    }

    @Override
    public void execute() {
        int userId = consoleInput.askPositiveInt("Enter User ID: ");
        Account account = userService.addAccount(userId);
        System.out.println("Account created successfully:\n" + account.toString());
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return consoleOperationType;
    }
}
