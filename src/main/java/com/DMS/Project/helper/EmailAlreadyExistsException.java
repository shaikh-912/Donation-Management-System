package com.DMS.Project.helper;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String mes){
        super(mes);
    }
}
