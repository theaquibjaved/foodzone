package com.aquib.food_zone.exception;

import com.aquib.food_zone.dto.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handlingException(
            MethodArgumentNotValidException e,
            HttpServletRequest request){

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.timestamp = LocalDateTime.now();
        errorResponse.status = 400;
        errorResponse.error = "Bad Request";
        errorResponse.message = e.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();
        errorResponse.path = request.getRequestURI();

        return ResponseEntity
                .status(400)
                .body(errorResponse);
    }

    @ExceptionHandler(DonorNotFoundException.class)
    public ResponseEntity<ErrorResponse> donorNotFoundException(
            DonorNotFoundException e,
            HttpServletRequest request){

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.timestamp = LocalDateTime.now();
        errorResponse.status = 404;
        errorResponse.error = "Not found";
        errorResponse.message = e.getMessage();
        errorResponse.path = request.getRequestURI();

        return ResponseEntity
                .status(404)
                .body(errorResponse);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> resourceNotFoundException(
            ResourceNotFoundException e,
            HttpServletRequest request) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.timestamp = LocalDateTime.now();
        errorResponse.status = 404;
        errorResponse.error = "Not Found";
        errorResponse.message = e.getMessage();
        errorResponse.path = request.getRequestURI();

        return ResponseEntity
                .status(404)
                .body(errorResponse);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> badRequestException(
            BadRequestException e,
            HttpServletRequest request) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.timestamp = LocalDateTime.now();
        errorResponse.status = 400;
        errorResponse.error = "Not Found";
        errorResponse.message = e.getMessage();
        errorResponse.path = request.getRequestURI();

        return ResponseEntity
                .status(400)
                .body(errorResponse);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> conflictException(
            ConflictException e,
            HttpServletRequest request) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.timestamp = LocalDateTime.now();
        errorResponse.status = 409;
        errorResponse.error = "Conflict";
        errorResponse.message = e.getMessage();
        errorResponse.path = request.getRequestURI();

        return ResponseEntity
                .status(409)
                .body(errorResponse);
    }
}
