package com.aluminibackend.api.module.notification.repository;

import com.aluminibackend.api.module.notification.entity.Notification;
import com.aluminibackend.api.module.notification.enums.NotificationCategory;
import com.aluminibackend.api.module.notification.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByUser_UserId(Long userId);

    List<Notification> findByUser_UserIdAndStatus(
            Long userId,
            NotificationStatus status
    );

    List<Notification> findByCategory(NotificationCategory category);

    List<Notification> findByStatus(NotificationStatus status);

    boolean existsByNotificationIdAndUser_Email(
            Long notificationId,
            String email
    );
}
