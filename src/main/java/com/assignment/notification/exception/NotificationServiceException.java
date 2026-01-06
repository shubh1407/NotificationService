package com.assignment.notification.exception;

public class NotificationServiceException extends RuntimeException{

    private final String message;

    public NotificationServiceException(String message){
        super(message);
        this.message=message;
    }
}
