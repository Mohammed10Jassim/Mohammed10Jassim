package com.rkt.app.exception;

public class AssetAlreadyExistException extends RuntimeException {
    public AssetAlreadyExistException(String message) {
        super(message);
    }
}
