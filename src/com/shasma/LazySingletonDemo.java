package com.shasma;

// Bonus: Lazy Initialization Singleton

class LazyLogger {
    // Step 1: Keep the instance null initially
    private static LazyLogger instance;

    // Step 2: Private constructor so no one else can create it
    private LazyLogger() {}

    // Step 3: Public method to return the same instance
    // Synchronized makes it safe in multi-threaded cases
    public static synchronized LazyLogger getInstance() {
        if (instance == null) {
            instance = new LazyLogger();
            System.out.println("Creating new LazyLogger instance...");
        }
        return instance;
    }

    // Simple log method
    public void log(String message) {
        System.out.println("[LazyLogger] " + message);
    }
}

public class LazySingletonDemo {
    public static void main(String[] args) {
        LazyLogger l1 = LazyLogger.getInstance();
        LazyLogger l2 = LazyLogger.getInstance();

        l1.log("First log message");
        l2.log("Second log message");

        System.out.println("Same instance? " + (l1 == l2));
    }
}
