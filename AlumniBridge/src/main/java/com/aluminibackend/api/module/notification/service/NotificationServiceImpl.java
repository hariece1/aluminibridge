package com.aluminibackend.api.module.notification.service;

import com.aluminibackend.api.module.alumniprofile.entity.AlumniProfile;
import com.aluminibackend.api.module.alumniprofile.repository.AlumniProfileRepository;
import com.aluminibackend.api.module.notification.dto.request.CreateNotificationRequest;
import com.aluminibackend.api.module.notification.dto.request.UpdateNotificationRequest;
import com.aluminibackend.api.module.notification.dto.response.NotificationResponse;
import com.aluminibackend.api.module.notification.entity.Notification;
import com.aluminibackend.api.module.notification.enums.NotificationCategory;
import com.aluminibackend.api.module.notification.enums.NotificationStatus;
import com.aluminibackend.api.module.notification.mapper.NotificationMapper;
import com.aluminibackend.api.module.notification.repository.NotificationRepository;
import com.aluminibackend.api.module.user.entity.User;
import com.aluminibackend.api.module.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final AlumniProfileRepository alumniProfileRepository;
    private final NotificationMapper mapper;

    @Override
    public NotificationResponse createNotification(CreateNotificationRequest request) {
        return createSystemNotification(
                request.getUserId(),
                request.getMessage(),
                request.getCategory()
        );
    }

    @Override
    public NotificationResponse createSystemNotification(
            Long userId,
            String message,
            NotificationCategory category
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Notification notification = Notification.builder()
                .user(user)
                .message(message)
                .category(category)
                .status(NotificationStatus.UNREAD)
                .build();

        return mapper.toResponse(notificationRepository.save(notification));
    }

    @Override
    public void createNotificationsForAlumniCommunity(
            String message,
            NotificationCategory category
    ) {
        alumniProfileRepository.findByCommunityOptInIs(true)
                .stream()
                .map(AlumniProfile::getUser)
                .forEach(user -> createSystemNotification(
                        user.getUserId(),
                        message,
                        category
                ));
    }

    @Override
    @Transactional(readOnly = true)
    public NotificationResponse getNotificationById(Long notificationId) {
        return mapper.toResponse(findNotificationById(notificationId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getAllNotifications() {
        return notificationRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUser_UserId(userId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUnreadNotificationsByUser(Long userId) {
        return notificationRepository
                .findByUser_UserIdAndStatus(userId, NotificationStatus.UNREAD)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByCategory(
            NotificationCategory category
    ) {
        return notificationRepository.findByCategory(category)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public NotificationResponse updateNotification(
            Long notificationId,
            UpdateNotificationRequest request
    ) {
        Notification notification = findNotificationById(notificationId);

        if (request.getMessage() != null) {
            notification.setMessage(request.getMessage());
        }

        if (request.getCategory() != null) {
            notification.setCategory(request.getCategory());
        }

        if (request.getStatus() != null) {
            notification.setStatus(request.getStatus());
        }

        return mapper.toResponse(notificationRepository.save(notification));
    }

    @Override
    public NotificationResponse markAsRead(Long notificationId) {
        Notification notification = findNotificationById(notificationId);
        notification.setStatus(NotificationStatus.READ);

        return mapper.toResponse(notificationRepository.save(notification));
    }

    @Override
    public NotificationResponse dismissNotification(Long notificationId) {
        Notification notification = findNotificationById(notificationId);
        notification.setStatus(NotificationStatus.DISMISSED);

        return mapper.toResponse(notificationRepository.save(notification));
    }

    @Override
    public void deleteNotification(Long notificationId) {
        Notification notification = findNotificationById(notificationId);
        notificationRepository.delete(notification);
    }

    private Notification findNotificationById(Long notificationId) {
        return notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException(
                        "Notification not found with ID: " + notificationId
                ));
    }
}
