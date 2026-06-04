package com.aluminibackend.api.module.auth.security;

import com.aluminibackend.api.module.notification.repository.NotificationRepository;
import com.aluminibackend.api.module.offboardingtask.repository.OffboardingTaskRepository;
import com.aluminibackend.api.module.user.entity.User;
import com.aluminibackend.api.module.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component("securityAccessService")
@RequiredArgsConstructor
public class SecurityAccessService {

    private static final Set<String> STAFF_AUTHORITIES = Set.of(
            "ROLE_ADMIN",
            "ROLE_HRBP",
            "ROLE_IT_OPS",
            "ROLE_ALUMNI_RELATIONS",
            "ROLE_TALENT_ACQUISITION"
    );

    private final UserRepository userRepository;
    private final NotificationRepository notificationRepository;
    private final OffboardingTaskRepository offboardingTaskRepository;

    public boolean canAccessUser(Long userId, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        if (hasStaffAuthority(authentication)) {
            return true;
        }

        return userRepository.findByEmail(authentication.getName())
                .map(User::getUserId)
                .map(currentUserId -> currentUserId.equals(userId))
                .orElse(false);
    }

    public boolean canAccessNotification(Long notificationId, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        if (hasStaffAuthority(authentication)) {
            return true;
        }

        return notificationRepository.existsByNotificationIdAndUser_Email(
                notificationId,
                authentication.getName()
        );
    }

    public boolean canAccessTask(Long taskId, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        if (hasStaffAuthority(authentication)) {
            return true;
        }

        return offboardingTaskRepository.existsByTaskIdAndAssignedTo_Email(
                taskId,
                authentication.getName()
        );
    }

    public boolean canAccessCaseTasks(Long caseId, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        if (hasStaffAuthority(authentication)) {
            return true;
        }

        return offboardingTaskRepository.existsByOffboardingCase_CaseIdAndAssignedTo_Email(
                caseId,
                authentication.getName()
        );
    }

    private boolean hasStaffAuthority(Authentication authentication) {
        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(STAFF_AUTHORITIES::contains);
    }
}
