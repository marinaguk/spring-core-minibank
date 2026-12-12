package com.example.operations;

public interface OperationCommand {

    void execute();
    ConsoleOperationType getOperationType();

}
