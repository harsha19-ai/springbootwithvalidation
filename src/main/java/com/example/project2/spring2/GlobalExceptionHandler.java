package com.example.project2.spring2;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArguentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> handleValidationException(MethodArguentNotValidException){
        Map<String,String> errors=new errors;
    ex.getBindingResult().getFieldErrors()
    .forEach(FieldError error->
        errors.put(error.getField().error.getDefaultMessage());
    return errors;
    }
}
