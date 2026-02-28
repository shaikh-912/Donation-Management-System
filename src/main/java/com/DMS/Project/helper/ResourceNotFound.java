package com.DMS.Project.helper;

public class ResourceNotFound extends RuntimeException {

    public ResourceNotFound(String mes){
        super(mes);
    }
    public ResourceNotFound(){
        super("Resource not found ");
    }
}
