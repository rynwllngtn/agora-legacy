package dev.rynwllngtn.agorabank.infrastructure.exceptions.business;

import dev.rynwllngtn.agorabank.infrastructure.exceptions.business.BusinessException.InsufficientFundsException;
import dev.rynwllngtn.agorabank.infrastructure.exceptions.business.BusinessException.InvalidAmountException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class BusinessExceptionHandler {

    @ExceptionHandler(value = InvalidAmountException.class)
    public ProblemDetail invalidAmount(InvalidAmountException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                                                                       "Valor fornecido é invalido para essa operação!");
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }

    @ExceptionHandler(value = InsufficientFundsException.class)
    public ProblemDetail insufficientFunds(InsufficientFundsException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                                                                       "Valor fornecido é invalido para essa operação!");
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }

}