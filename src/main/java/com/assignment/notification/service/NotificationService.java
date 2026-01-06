package com.assignment.notification.service;

import com.assignment.notification.channel.NotificationChannel;
import com.assignment.notification.exception.NotificationServiceException;
import com.assignment.notification.model.request.NotificationRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class NotificationService {

    private final Map<String, NotificationChannel> notificationChannelMap;

    public void sendNotification(NotificationRequest request){
        NotificationChannel channel = notificationChannelMap.get(request.getPreference().getChannelPreference().getType());
        if(channel==null){
            throw new NotificationServiceException("Unsupported Notification Channel");
        }
        channel.sendNotification(request);
    }
}
