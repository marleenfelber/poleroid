package io.github.marleenfelber.poleroid.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.github.marleenfelber.poleroid.move.MoveNotFoundException;

// this class gives all controllers advice on how to handle errors
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    // method is used, when a MoveNotFoundException is thrown somewhere
    @ExceptionHandler(MoveNotFoundException.class)
    public ProblemDetail handleMoveNotFound(MoveNotFoundException exception) {

        /* ProblemDetail = standard format for error messages in REST APIs
           HttpStatus.NOT_FOUND = status code 404
           exception.getMessage() = error message from super(...) → "Move with id 99 not found." */
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
    }
}
