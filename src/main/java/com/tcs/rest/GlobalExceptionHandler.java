package com.tcs.rest;

import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public String handleException(ProductNotFoundException ex) {
        return ex.getMessage();
    }
}