package com.assignment.notification.enums;

import lombok.Getter;

@Getter
public enum NotificationType {

    SMS("sms"),EMAIL("email"),WHATSAPP("whatsapp");

    private final String type;

    NotificationType(String type){
        this.type=type;
    }
}
