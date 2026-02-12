package com.rkt.app.exception;

public class RoleNotPresentException extends RuntimeException {
    public RoleNotPresentException(String message){
        super(message);
    }
}
