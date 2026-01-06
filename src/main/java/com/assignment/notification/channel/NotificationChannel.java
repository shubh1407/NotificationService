package com.assignment.notification.channel;

import com.assignment.notification.model.request.NotificationRequest;

public interface NotificationChannel {

    public void sendNotification(NotificationRequest notificationRequest);

    public String getType();
}
