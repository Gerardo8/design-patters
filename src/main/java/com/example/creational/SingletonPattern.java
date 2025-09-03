package com.example.creational;

/*
    Intent: Ensure a class has only one instance and provide a global point of access to it.
 */

public class SingletonPattern {

    private static SingletonPattern instance;

    private SingletonPattern() {
        // Private constructor to prevent instantiation
    }

    public static SingletonPattern getInstance() {
        if (instance == null) {
            instance = new SingletonPattern();
        }
        return instance;
    }

    // Other methods and fields as needed

}
