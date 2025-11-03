package com.shasma;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Simple Logger using Singleton pattern
class Logger {
    // Only one instance exists
    private static final Logger INSTANCE = new Logger();

    // Private constructor stops "new Logger()" from outside
    private Logger() {}

    // Public method to get the same instance every time
    public static Logger getInstance() {
        return INSTANCE;
    }

    // Adds a timestamp before printing the message
    public void log(String message) {
        String time = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[" + time + "] " + message);
    }
}

public class SingletonDemo {
    public static void main(String[] args) {
        // Getting the logger instance twice
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Both will print messages with timestamps
        logger1.log("Program started");
        logger2.log("Logging another message");

        // Show both are the same object
        System.out.println("Same instance? " + (logger1 == logger2));
    }
}
