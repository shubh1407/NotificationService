package com.assignment.notification.channel.impl;

import com.assignment.notification.channel.NotificationChannel;
import com.assignment.notification.enums.NotificationType;
import com.assignment.notification.model.request.NotificationRequest;
import org.springframework.stereotype.Service;

@Service("sms")
public class SmsNotificationChannel implements NotificationChannel {

    @Override
    public void sendNotification(NotificationRequest notificationRequest) {

    }

    @Override
    public String getType() {
        return NotificationType.SMS.getType();
    }
}
