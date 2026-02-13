package com.product.general_stores.exception;

public class JwtTokenExpiresException extends Exception{

    public JwtTokenExpiresException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }
}
