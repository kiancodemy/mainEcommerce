package com.ecommerce.main.common.exception;

public class TokenExpiration extends RuntimeException{
    public TokenExpiration(String message) {
        super(message);
    }
}
