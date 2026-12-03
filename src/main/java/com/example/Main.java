package com.example;

import com.example.config.ApplicationConfiguration;
import com.example.console.OperationsConsoleListener;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);

        OperationsConsoleListener listener = context.getBean(OperationsConsoleListener.class);
        listener.start();

    }

}
