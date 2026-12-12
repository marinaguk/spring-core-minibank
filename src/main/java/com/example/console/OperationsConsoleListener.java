package com.example.console;

import com.example.operations.ConsoleOperationType;
import com.example.operations.OperationCommand;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// слушает консольный ввод и вызывает нужные методы сервисов
@Component
public class OperationsConsoleListener {

    private final Map<ConsoleOperationType, OperationCommand> operationCommands;
    private final ConsoleInput consoleInput;
    StringBuilder availableOperations =  new StringBuilder();

    public OperationsConsoleListener(List<OperationCommand> listOperationCommands,  ConsoleInput consoleInput) {
        this.consoleInput = consoleInput;
        this.operationCommands = new HashMap<>();
        for (OperationCommand operationCommand : listOperationCommands) {
            this.operationCommands.put(operationCommand.getOperationType(), operationCommand);
            availableOperations.append(operationCommand.getOperationType()).append("\n");
        }
    }

    public void start() {

        System.out.println("MiniBank started. Type EXIT to stop. " +
                "\nAvailable commands:\n" +
                availableOperations);

        while (true) {
            ConsoleOperationType operationType = consoleInput.askCommandType();

            try {
                operationCommands.get(operationType).execute();
            } catch (ExitException e) {
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }
    }


}
