package com.johan.OrderAPI.exception;

public class ResorceNotFoundException extends RuntimeException {
    
    public ResorceNotFoundException(String message){
        super(message);
    }
}
