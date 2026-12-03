package com.patricia.secretrecipes.exception;

public class UserAlreadyExistsException extends RuntimeException {

    private String code;

    public UserAlreadyExistsException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
