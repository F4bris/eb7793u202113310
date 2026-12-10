package com.cold.chain.eb7793u202113310.storage.domain.exceptions;

public class InsufficientCapacityException extends StorageDomainException{
    public InsufficientCapacityException(){
        super("error.capacity.insufficient");
    }
}
