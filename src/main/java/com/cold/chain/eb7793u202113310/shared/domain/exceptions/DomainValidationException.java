package com.cold.chain.eb7793u202113310.shared.domain.exceptions;

public class DomainValidationException extends RuntimeException {

    private final String messageKey;

    public DomainValidationException(String messageKey) {
        super(messageKey);
        this.messageKey = messageKey;
    }
}