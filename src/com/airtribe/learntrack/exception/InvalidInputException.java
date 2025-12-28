package com.airtribe.learntrack.exception;

public class InvalidInputException extends Exception{
    public InvalidInputException() {
        super("Invalid Input Exception");
    }

    public InvalidInputException(String message) {
        super(message);
    }
}
