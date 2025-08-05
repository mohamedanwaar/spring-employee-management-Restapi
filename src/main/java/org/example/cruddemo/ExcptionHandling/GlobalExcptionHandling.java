package org.example.cruddemo.ExcptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExcptionHandling {
    // This class will handle global exceptions for the application
    // You can define methods here to handle specific exceptions
    // For example, you can use @ExceptionHandler to catch specific exceptions
    // and return a custom response

//     Example:
     @ExceptionHandler(EmployeeExption.class)
     public ResponseEntity<ExcptionResponce> handleEmployeeNotFound(EmployeeExption ex) {

         ExcptionResponce responseError = new ExcptionResponce(HttpStatus.NOT_FOUND.value(), ex.getMessage(), LocalDateTime.now().toString());
         return new ResponseEntity<>(responseError, HttpStatus.NOT_FOUND);
     }

     @ExceptionHandler
    public  ResponseEntity<ExcptionResponce> handleEmployeeAlreadyExist(Exception ex) {
         ExcptionResponce responceError = new ExcptionResponce(HttpStatus.BAD_REQUEST.value(), ex.getMessage(), LocalDateTime.now().toString());
         return new ResponseEntity<>(responceError, HttpStatus.BAD_REQUEST);
     }
}
