package com.example.console;

public class ExitException extends RuntimeException {
    public ExitException() {
        super("Exit");
    }
}
