package com.distance.distancecalculator.exception;

/** Thrown when signing up with an email that is already registered (HTTP 409). */
public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(String email) {
        super("An account with email '" + email + "' already exists");
    }
}
