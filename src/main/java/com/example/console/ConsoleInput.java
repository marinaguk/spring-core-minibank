package com.example.console;

import com.example.operations.ConsoleOperationType;
import org.springframework.stereotype.Component;

import java.util.Scanner;

// единая точка чтения и валидации ввода
@Component
public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public ConsoleOperationType askCommandType() {
        while (true) {
            try {
                System.out.println("Enter command type:");
                String commandType = read().toUpperCase();
                return ConsoleOperationType.valueOf(commandType);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid command type");
            }
        }
    }

    public String askLogin() {
        while (true) {
            try {
                System.out.println("Enter login:");
                return read();
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid login");
            }
        }
    }

    public int askPositiveInt(String message) {
        while (true) {
            try {
                System.out.println(message);
                int result = Integer.parseInt(read());

                if (result <= 0) {
                    throw new IllegalArgumentException();
                }

                return result;

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid value");
            }
        }
    }

    private String read() {
        if (!scanner.hasNextLine()){
            throw new ExitException();
        }

        String result = scanner.nextLine().trim();
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Empty input");
        }

        if (result.equalsIgnoreCase("EXIT")) {
            throw new ExitException();
        }
        return result;
    }

}
