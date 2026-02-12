package com.rkt.app.advice;

import com.rkt.app.exception.RoleAlreadyExistsException;
import com.rkt.app.exception.RoleNotPresentException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class RoleExceptionHandler {


    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(RoleAlreadyExistsException.class)
    public Map<String, String> handleRoleAlreadyExistsException(RoleAlreadyExistsException ex) {
        Map<String,String> errorMap = new HashMap<>();

        errorMap.put("errorMessage",ex.getMessage());
        return errorMap;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(RoleNotPresentException.class)
    public Map<String, String> handleRoleNotPresentException(RoleNotPresentException ex) {
        Map<String,String> errorMap = new HashMap<>();

        errorMap.put("errorMessage",ex.getMessage());
        return errorMap;
    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> handleSQLException(SQLIntegrityConstraintViolationException exception) {
        Map<String, String> errorMap = new HashMap<>();
        errorMap.put("errorMessage"," Entry already exist");

//        exception.getBindingResult().getFieldErrors().forEach(error ->{
//            errorMap.put(error.getField(),error.getDefaultMessage());
//        });

        return errorMap;
    }
}
