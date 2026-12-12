package com.example.operations.commands;

import com.example.console.ConsoleInput;
import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import com.example.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class AccountCloseCommand implements OperationCommand {

    private final ConsoleOperationType  consoleOperationType = ConsoleOperationType.ACCOUNT_CLOSE;
    private final UserService userService;
    private final ConsoleInput consoleInput;

    public AccountCloseCommand(UserService userService, ConsoleInput consoleInput) {
        this.consoleInput = consoleInput;
        this.userService = userService;
    }

    @Override
    public void execute() {
        int accountId = consoleInput.askPositiveInt("Enter account id: ");
        userService.closeAccount(accountId);
        System.out.println("Account " + accountId +" closed. Amount have been transferred to the first account");
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return consoleOperationType;
    }
}
