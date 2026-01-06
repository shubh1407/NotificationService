package com.assignment.notification.config;

import com.assignment.notification.channel.NotificationChannel;
import com.assignment.notification.channel.impl.EmailNotificationChannel;
import com.assignment.notification.channel.impl.SmsNotificationChannel;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
@AllArgsConstructor
public class NotificationConfiguration {

    private final List<NotificationChannel> notificationChannelList;

    @Bean
    public Map<String, NotificationChannel> notificationChannelMap(){
        Map<String,NotificationChannel> notificationChannelMap = new HashMap<>();

        notificationChannelList.forEach(
                notificationChannel -> notificationChannelMap.put(notificationChannel.getType(),notificationChannel)
        );
        return notificationChannelMap;
    }
}
