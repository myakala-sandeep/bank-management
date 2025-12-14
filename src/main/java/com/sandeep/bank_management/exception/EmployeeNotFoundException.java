package com.sandeep.bank_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ResponseStatus;

 @ControllerAdvice
public class EmployeeNotFoundException extends RuntimeException{


   public EmployeeNotFoundException(String message)
    {
        super(message);
    }

}
