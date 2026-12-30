package com.threetaps.api.exceptions;

public class EmailAlreadyRegisteredException extends RuntimeException {

    public EmailAlreadyRegisteredException(
        String message
    ){
        super(message);
    } 
    
}
