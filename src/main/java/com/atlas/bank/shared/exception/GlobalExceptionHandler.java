package com.atlas.bank.shared.exception;

import com.atlas.bank.account.exception.AccountNotFoundException;
import com.atlas.bank.transaction.exception.AccountNotActiveException;
import com.atlas.bank.transaction.exception.InsufficientFoundsException;
import com.atlas.bank.transaction.service.exception.FraudCheckException;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(AccountNotFoundException.class)
  public ProblemDetail handleAccountNotFound(AccountNotFoundException ex) {

    var problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());

    problem.setTitle("Cuenta no encontrada");
    return problem;
  }

  @ExceptionHandler(InsufficientFoundsException.class)
  public ProblemDetail handleInsufficientFoundsException(InsufficientFoundsException ex) {

    var problem = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(422), ex.getMessage());

    problem.setTitle("Fondos insuficientes!");
    return problem;
  }

  @ExceptionHandler(AccountNotActiveException.class)
  public ProblemDetail hadleAccountNotActiveException(AccountNotActiveException ex) {

    var problem = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(422), ex.getMessage());

    problem.setTitle("Cuenta no activa!");
    return problem;
  }

  @ExceptionHandler(Exception.class)
  public ProblemDetail handleGeneral(Exception ex) {

    var problem =
        ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Error del servicio!");

    problem.setTitle("Error Validacion!");
    return problem;
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ProblemDetail handleGeneral(MethodArgumentNotValidException ex) {

    var problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
    problem.setTitle("Error de validacion!");

    List<String> errors = new ArrayList<>();

    ex.getBindingResult().getFieldErrors().stream()
        .forEach(e -> errors.add(e.getField() + ":" + e.getDefaultMessage()));

    ex.getBindingResult().getGlobalErrors().forEach(e -> errors.add(e.getDefaultMessage()));

    problem.setProperty("errors", errors);

    return problem;
  }

  @ExceptionHandler(FraudCheckException.class)
  public ProblemDetail handleFraudException(FraudCheckException ex) {

    var problem = ProblemDetail.forStatusAndDetail(
        HttpStatusCode.valueOf(422),
        ex.getMessage());

    problem.setTitle("Operacion bloqueda por fraude!");
    return problem;
  }
}
