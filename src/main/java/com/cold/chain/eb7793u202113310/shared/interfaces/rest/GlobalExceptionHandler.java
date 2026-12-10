package com.cold.chain.eb7793u202113310.shared.interfaces.rest;

import com.cold.chain.eb7793u202113310.shared.application.result.ApplicationError;
import com.cold.chain.eb7793u202113310.shared.domain.exceptions.DomainValidationException;
import com.cold.chain.eb7793u202113310.shared.interfaces.rest.resources.ErrorResource;
import com.cold.chain.eb7793u202113310.shared.interfaces.rest.transform.ErrorResourceAssembler;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final ErrorResourceAssembler errorResourceAssembler;

    public GlobalExceptionHandler(ErrorResourceAssembler errorResourceAssembler) {
        this.errorResourceAssembler = errorResourceAssembler;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResource> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        var fields = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField())
                .distinct()
                .collect(Collectors.joining(", "));
        var message = errorResourceAssembler.localize("error.validation");
        if (!fields.isBlank()) {
            message = message + " (" + fields + ")";
        }
        return errorResourceAssembler.toResponse(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResource> handleUnreadable(Exception ex) {
        return errorResourceAssembler.toResponse(ApplicationError.validation("error.validation.malformed"));
    }

    @ExceptionHandler(DomainValidationException.class)
    public ResponseEntity<ErrorResource> handleDomainValidation(DomainValidationException ex) {
        return errorResourceAssembler.toResponse(ApplicationError.validation(ex.getMessageKey()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResource> handleIllegalArgument(IllegalArgumentException ex) {
        return errorResourceAssembler.toResponse(ApplicationError.validation("error.validation"));
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<ErrorResource> handleOptimisticLocking(OptimisticLockingFailureException ex) {
        return errorResourceAssembler.toResponse(ApplicationError.conflict("error.station.unavailable"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResource> handleException(Exception ex) {
        if (ex instanceof ErrorResponse errorResponse) {
            HttpStatusCode status = errorResponse.getStatusCode();
            var key = status.is4xxClientError() ? "error.request.rejected" : "error.unexpected";
            return ResponseEntity.status(status)
                    .body(new ErrorResource(status.value(), errorResourceAssembler.localize(key)));
        }
        return errorResourceAssembler.toResponse(ApplicationError.unexpected("error.unexpected"));
    }
}