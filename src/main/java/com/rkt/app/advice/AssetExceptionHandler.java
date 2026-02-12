package com.rkt.app.advice;

import com.rkt.app.exception.AssetAlreadyExistException;
import com.rkt.app.exception.AssetNotPresentException;
import com.rkt.app.exception.RoleAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class AssetExceptionHandler {
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(AssetAlreadyExistException.class)
    public Map<String, String> handleAssetAlreadyExistsException(AssetAlreadyExistException ex) {
        Map<String,String> errorMap = new HashMap<>();

        errorMap.put("errorMessage",ex.getMessage());
        return errorMap;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(AssetNotPresentException.class)
    public Map<String, String> handleAssetNotPresentException(AssetNotPresentException ex) {
        Map<String,String> errorMap = new HashMap<>();

        errorMap.put("errorMessage",ex.getMessage());
        return errorMap;
    }

}
