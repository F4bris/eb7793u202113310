package com.cold.chain.eb7793u202113310.shared.interfaces.rest.transform;

import com.cold.chain.eb7793u202113310.shared.application.result.ApplicationError;
import com.cold.chain.eb7793u202113310.shared.application.result.ApplicationErrorType;
import com.cold.chain.eb7793u202113310.shared.interfaces.rest.resources.ErrorResource;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ErrorResourceAssembler {

    private final MessageSource messageSource;

    public ErrorResourceAssembler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public static HttpStatus toStatus(ApplicationErrorType type) {
        return switch (type) {
            case VALIDATION -> HttpStatus.BAD_REQUEST;
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
            case CONFLICT -> HttpStatus.CONFLICT;
            case BUSINESS_RULE_VIOLATION -> HttpStatus.valueOf(422);
            case UNEXPECTED -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }

    public ResponseEntity<ErrorResource> toResponse(ApplicationError error) {
        return toResponse(toStatus(error.type()), localize(error.messageKey()));
    }

    public ResponseEntity<ErrorResource> toResponse(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new ErrorResource(status.value(), message));
    }

    public String localize(String messageKey) {
        return messageSource.getMessage(messageKey, null, messageKey, LocaleContextHolder.getLocale());
    }
}