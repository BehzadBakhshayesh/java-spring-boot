package com.example.demo.exception;

public class WeakPasswordException extends RuntimeException {

    public WeakPasswordException() {
        super("Password must be at least 8 characters");
    }
}