package com.example.operations.commands;

import com.example.account.AccountService;
import com.example.console.ConsoleInput;
import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountTransferCommand implements OperationCommand {

    private final ConsoleOperationType consoleOperationType =  ConsoleOperationType.ACCOUNT_TRANSFER;
    private final ConsoleInput consoleInput;
    private final AccountService accountService;

    public AccountTransferCommand(ConsoleInput consoleInput, AccountService accountService) {
        this.consoleInput = consoleInput;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        int fromId = consoleInput.askPositiveInt("Enter source account id:");
        int toId = consoleInput.askPositiveInt("Enter target account id:");
        int amount = consoleInput.askPositiveInt("Enter amount:");

        double commission = accountService.transfer(fromId, toId, amount);

        System.out.println("Transfer completed from account "
                + fromId + " to account " + toId
                + ".");

        if (commission == 0) {
            System.out.println("Amount: " + amount + " (no commission, same user)");
        } else {
            System.out.println("Amount: " + amount
                    + ", commission: " + commission*amount
                    + ", recipient received: " + amount*(1-commission));
        }
    }
    @Override
    public ConsoleOperationType getOperationType() {
        return consoleOperationType;
    }
}
