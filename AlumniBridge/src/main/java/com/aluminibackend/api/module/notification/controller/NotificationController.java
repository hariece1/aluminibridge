package com.aluminibackend.api.module.notification.controller;

import com.aluminibackend.api.module.notification.dto.request.CreateNotificationRequest;
import com.aluminibackend.api.module.notification.dto.request.UpdateNotificationRequest;
import com.aluminibackend.api.module.notification.dto.response.NotificationResponse;
import com.aluminibackend.api.module.notification.enums.NotificationCategory;
import com.aluminibackend.api.module.notification.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PreAuthorize("hasAnyRole('ADMIN', 'HRBP', 'ALUMNI_RELATIONS', 'TALENT_ACQUISITION')")
    @PostMapping
    public ResponseEntity<NotificationResponse> createNotification(
            @Valid @RequestBody CreateNotificationRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(notificationService.createNotification(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HRBP')")
    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getAllNotifications() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{notificationId}")
    public ResponseEntity<NotificationResponse> getNotificationById(
            @PathVariable Long notificationId
    ) {
        return ResponseEntity.ok(
                notificationService.getNotificationById(notificationId)
        );
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotificationResponse>> getNotificationsByUser(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                notificationService.getNotificationsByUser(userId)
        );
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/user/{userId}/unread")
    public ResponseEntity<List<NotificationResponse>> getUnreadNotificationsByUser(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                notificationService.getUnreadNotificationsByUser(userId)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HRBP', 'ALUMNI_RELATIONS', 'TALENT_ACQUISITION')")
    @GetMapping("/category/{category}")
    public ResponseEntity<List<NotificationResponse>> getNotificationsByCategory(
            @PathVariable NotificationCategory category
    ) {
        return ResponseEntity.ok(
                notificationService.getNotificationsByCategory(category)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HRBP', 'ALUMNI_RELATIONS', 'TALENT_ACQUISITION')")
    @PutMapping("/{notificationId}")
    public ResponseEntity<NotificationResponse> updateNotification(
            @PathVariable Long notificationId,
            @Valid @RequestBody UpdateNotificationRequest request
    ) {
        return ResponseEntity.ok(
                notificationService.updateNotification(notificationId, request)
        );
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping("/{notificationId}/read")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable Long notificationId
    ) {
        return ResponseEntity.ok(
                notificationService.markAsRead(notificationId)
        );
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping("/{notificationId}/dismiss")
    public ResponseEntity<NotificationResponse> dismissNotification(
            @PathVariable Long notificationId
    ) {
        return ResponseEntity.ok(
                notificationService.dismissNotification(notificationId)
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{notificationId}")
    public ResponseEntity<Void> deleteNotification(
            @PathVariable Long notificationId
    ) {
        notificationService.deleteNotification(notificationId);
        return ResponseEntity.noContent().build();
    }
}