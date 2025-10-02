package com.example.shop.exception;

import org.springframework.http.HttpStatus;

public class CustomException extends IllegalArgumentException{
    public CustomException(String message) {
        super(message);
    }
}
