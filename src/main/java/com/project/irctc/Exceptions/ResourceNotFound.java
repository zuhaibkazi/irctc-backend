package com.project.irctc.Exceptions;

public class ResourceNotFound extends RuntimeException{
    public ResourceNotFound() {
        super("Resource Not Found!!");
    }
    public ResourceNotFound(String message) {
        super(message);
    }
}
