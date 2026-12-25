package com.e_commerce.learning.exception;

import com.e_commerce.learning.exception.category.CategoryNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handelInternalServerError(Exception exception) {
        log.error("Unexpected internal server error: {}", exception.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                  ErrorResponse.builder()
                          .timestamp(Instant.now())
                          .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                          .message("An unexpected error occurred. Please try again later.")
                          .code("INTERNAL_SERVER_ERROR")
                          .build()
                );
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handelCategoryNotFoundException(CategoryNotFoundException categoryNotFoundException) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(
                        ErrorResponse.builder()
                                .timestamp(Instant.now())
                                .status(HttpStatus.NOT_FOUND.value())
                                .message(categoryNotFoundException.getMessage())
                                .code("CATEGORY_NOT_FOUND")
                                .build()
                );
    }
}
