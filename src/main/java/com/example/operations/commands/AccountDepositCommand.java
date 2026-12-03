package com.example.operations.commands;

import com.example.account.AccountService;
import com.example.console.ConsoleInput;
import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountDepositCommand implements OperationCommand {

    private final ConsoleOperationType consoleOperationType = ConsoleOperationType.ACCOUNT_DEPOSIT;
    private final AccountService accountService;
    private final ConsoleInput consoleInput;

    public AccountDepositCommand(AccountService accountService, ConsoleInput consoleInput) {
        this.accountService = accountService;
        this.consoleInput = consoleInput;
    }

    @Override
    public void execute() {
        int id = consoleInput.askPositiveInt("Enter Account ID: ");
        int depositAmount = consoleInput.askPositiveInt("Enter Deposit amount: ");
        int resultAmount = accountService.deposit(id, depositAmount);
        System.out.println("Account deposited successfully, new balance: " + resultAmount);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return consoleOperationType;
    }
}
