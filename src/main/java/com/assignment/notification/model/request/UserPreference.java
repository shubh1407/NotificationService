package com.assignment.notification.model.request;

import com.assignment.notification.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class UserPreference {

    private NotificationType channelPreference;
}
