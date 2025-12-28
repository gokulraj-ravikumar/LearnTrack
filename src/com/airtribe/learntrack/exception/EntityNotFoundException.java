package com.airtribe.learntrack.exception;

public class EntityNotFoundException extends Exception{

    public EntityNotFoundException() {
        super("Entity not found Exception");
    }
    public EntityNotFoundException(String message) {
        super(message);
    }

}
