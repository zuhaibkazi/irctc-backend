package com.project.irctc.Exceptions;

import com.project.irctc.DTO.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@ControllerAdvice
@RestControllerAdvice
public class GlobalExceptionsHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse> noSuchException(NoSuchElementException exception){
        ErrorResponse errorResponse = new ErrorResponse("train not found "+exception.getMessage(),"404",false);
        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFound exception){
        ErrorResponse errorResponse = new ErrorResponse("train not found "+exception.getMessage(),"404",false);
        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
//        ErrorResponse errorResponse = new ErrorResponse("not valid fieds","404",false);
//        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        Map<String,String> errorResponse = new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(
                x->{
                    String message = x.getDefaultMessage();
                    errorResponse.put(x.getField(),message);
                }
        );
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<?> handleSQLIntegrityConstraintViolationException(SQLIntegrityConstraintViolationException exception){
        ErrorResponse errorResponse = new ErrorResponse(exception.getMessage(), "406",false);
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_ACCEPTABLE);
    }
}
