package com.aluminibackend.api.module.notification.dto.request;

import com.aluminibackend.api.module.notification.enums.NotificationCategory;
import com.aluminibackend.api.module.notification.enums.NotificationStatus;
import lombok.Data;

@Data
public class UpdateNotificationRequest {

    private String message;

    private NotificationCategory category;

    private NotificationStatus status;
}