package com.aluminibackend.api.module.notification.service;

import com.aluminibackend.api.module.notification.dto.request.CreateNotificationRequest;
import com.aluminibackend.api.module.notification.dto.request.UpdateNotificationRequest;
import com.aluminibackend.api.module.notification.dto.response.NotificationResponse;
import com.aluminibackend.api.module.notification.enums.NotificationCategory;
import com.aluminibackend.api.module.notification.enums.NotificationStatus;

import java.util.List;

public interface NotificationService {

    NotificationResponse createNotification(CreateNotificationRequest request);

    NotificationResponse createSystemNotification(
            Long userId,
            String message,
            NotificationCategory category
    );

    void createNotificationsForAlumniCommunity(
            String message,
            NotificationCategory category
    );

    NotificationResponse getNotificationById(Long notificationId);

    List<NotificationResponse> getAllNotifications();

    List<NotificationResponse> getNotificationsByUser(Long userId);

    List<NotificationResponse> getUnreadNotificationsByUser(Long userId);

    List<NotificationResponse> getNotificationsByCategory(NotificationCategory category);

    NotificationResponse updateNotification(
            Long notificationId,
            UpdateNotificationRequest request
    );

    NotificationResponse markAsRead(Long notificationId);

    NotificationResponse dismissNotification(Long notificationId);

    void deleteNotification(Long notificationId);
}
