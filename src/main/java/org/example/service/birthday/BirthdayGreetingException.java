package org.example.service.birthday;

/**
 * Exception for birthday greeting service errors
 */
public class BirthdayGreetingException extends RuntimeException {
    public BirthdayGreetingException(String message) {
        super(message);
    }

    public BirthdayGreetingException(String message, Throwable cause) {
        super(message, cause);
    }
}

