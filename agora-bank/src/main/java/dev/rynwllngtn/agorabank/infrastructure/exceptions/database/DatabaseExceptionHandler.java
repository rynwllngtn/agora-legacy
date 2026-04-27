package dev.rynwllngtn.agorabank.infrastructure.exceptions.database;

import dev.rynwllngtn.agorabank.infrastructure.exceptions.database.DatabaseException.ResourceNotFoundException;
import dev.rynwllngtn.agorabank.infrastructure.exceptions.database.DatabaseException.UserConstraintException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class DatabaseExceptionHandler {

    @ExceptionHandler(value = ResourceNotFoundException.class)
    public ProblemDetail resourceNotFound(ResourceNotFoundException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                                                                       e.getMessage());
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }

    @ExceptionHandler(value = UserConstraintException.class)
    public ProblemDetail userConstraint(UserConstraintException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                                                                       "User have an open account associated!");
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }

}