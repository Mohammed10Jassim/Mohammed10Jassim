package com.rkt.app.exception;

public class AssetNotPresentException extends RuntimeException {
    public AssetNotPresentException(String message) {
        super(message);
    }
}
