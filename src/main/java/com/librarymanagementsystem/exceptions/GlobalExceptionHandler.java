package com.librarymanagementsystem.exceptions;

import com.librarymanagementsystem.dto.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserIdNotFoundException.class)
    public ResponseEntity<ResponseStructure> handleUserIdNotFoundException(UserIdNotFoundException e) {

        ResponseStructure response = new ResponseStructure(
                e.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                null
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }


    @ExceptionHandler(DatabaseIsEmpty.class)
    public ResponseEntity<ResponseStructure> handleDatabaseIsEmpty(DatabaseIsEmpty e) {

        ResponseStructure response = new ResponseStructure(
                e.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                null
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }


    // Catch-all exception handler
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseStructure> handleGeneralException(Exception e) {

        ResponseStructure response = new ResponseStructure(
                "INTERNAL_SERVER_ERROR",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                null
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
