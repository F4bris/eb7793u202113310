package com.cold.chain.eb7793u202113310.storage.domain.exceptions;
import lombok.Getter;

public abstract class StorageDomainException extends RuntimeException{
    private final String messageKey;
    protected StorageDomainException(String messageKey){
        super(messageKey);
        this.messageKey = messageKey;
    }
}
