package com.example.operations.commands;

import com.example.account.AccountService;
import com.example.console.ConsoleInput;
import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountWithdrawCommand implements OperationCommand {

    private final ConsoleOperationType consoleOperationType = ConsoleOperationType.ACCOUNT_WITHDRAW;
    private final AccountService accountService;
    private final ConsoleInput consoleInput;

    public AccountWithdrawCommand(AccountService accountService, ConsoleInput consoleInput) {
        this.accountService = accountService;
        this.consoleInput = consoleInput;
    }

    @Override
    public void execute() {
        int id = consoleInput.askPositiveInt("Enter Account ID: ");
        int withdrawAmount = consoleInput.askPositiveInt("Enter Withdraw amount: ");
        int resultAmount = accountService.withdraw(id, withdrawAmount);
        System.out.println("Amount successfully withdrawn from the account, new balance: " + resultAmount);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return consoleOperationType;
    }
}
