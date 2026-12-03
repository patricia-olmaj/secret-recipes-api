package com.patricia.secretrecipes.exception;

public class RecipeNotFoundException extends RuntimeException {

    private String code;

    public RecipeNotFoundException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode(){
        return code;
    }
}
