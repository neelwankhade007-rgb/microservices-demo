package com.RBU.exception;

public class InvalidTeamException extends RuntimeException {

    public InvalidTeamException() {}

    public InvalidTeamException(String message) {
        super(message);
    }
}
