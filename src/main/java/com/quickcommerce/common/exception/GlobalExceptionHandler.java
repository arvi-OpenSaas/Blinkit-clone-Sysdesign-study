package com.quickcommerce.common.exception;

import com.quickcommerce.common.dto.ErrorResponse;
import com.quickcommerce.product.exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFoundException(ProductNotFoundException ex){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(),"PRODUCT_NOT_FOUND",ex.getMessage(), Instant.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(InvalidPaginationException.class)
    public ResponseEntity<ErrorResponse> handleInvalidPaginationException(InvalidPaginationException ex){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(),"INVALID_PAGINATION",ex.getMessage(), Instant.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        //Empty map which we will use to organize the error and its validation messages
        Map<String, List<String>> fieldErrors = new HashMap<>();

        // it contains validation messages for each objects which is provided by spring
        List<FieldError> errors = ex.getBindingResult().getFieldErrors();

        //We iterate all the error messages we got from spring and insert it into fieldErrros
        for(FieldError e : errors){
            String fieldName = e.getField();
            String message = e.getDefaultMessage();
            //computeIfAbsent will create arraylist if there is none in first, after that if there is arraylist already it will add the following values to it.
            fieldErrors.computeIfAbsent(fieldName, k -> new ArrayList<>()).add(message);

        }

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(),"VALIDATION_FAILED","Request validation failed",Instant.now(),fieldErrors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
}
