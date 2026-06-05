package com.aluminibackend.api.module.alumnicommunication.service;

import com.aluminibackend.api.module.alumnicommunication.dto.request.CreateCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.request.SendCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.request.UpdateCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.response.AlumniCommunicationResponse;
import com.aluminibackend.api.module.alumnicommunication.entity.AlumniCommunication;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationChannel;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationStatus;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;
import com.aluminibackend.api.module.alumnicommunication.mapper.AlumniCommunicationMapper;
import com.aluminibackend.api.module.alumnicommunication.repository.AlumniCommunicationRepository;
import com.aluminibackend.api.module.audit.service.AuditLogService;
import com.aluminibackend.api.module.notification.enums.NotificationCategory;
import com.aluminibackend.api.module.notification.service.NotificationService;
import com.aluminibackend.api.module.user.entity.User;
import com.aluminibackend.api.module.user.enums.UserRole;
import com.aluminibackend.api.module.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AlumniCommunicationServiceImpl
        implements AlumniCommunicationService {

    private final AlumniCommunicationRepository communicationRepository;
    private final UserRepository userRepository;
    private final AlumniCommunicationMapper mapper;
    private final NotificationService notificationService;
    private final AuditLogService auditLogService;

    @Override
    public AlumniCommunicationResponse createCommunication(
            CreateCommunicationRequest request
    ) {
        User sentBy = userRepository.findById(request.getSentById())
                .orElseThrow(() -> new RuntimeException("Sender user not found"));

        if (sentBy.getRole() != UserRole.ADMIN
                && sentBy.getRole() != UserRole.ALUMNI_RELATIONS) {
            throw new RuntimeException("Only ADMIN or ALUMNI_RELATIONS can create communication");
        }

        AlumniCommunication communication = AlumniCommunication.builder()
                .subject(request.getSubject())
                .messageBody(request.getMessageBody())
                .channel(request.getChannel())
                .communicationType(request.getCommunicationType())
                .targetAudience(request.getTargetAudience())
                .sentBy(sentBy)
                .scheduledAt(request.getScheduledAt())
                .totalRecipients(
                        request.getTotalRecipients() != null
                                ? request.getTotalRecipients()
                                : 0
                )
                .deliveredCount(0)
                .openedCount(0)
                .clickedCount(0)
                .status(CommunicationStatus.DRAFT)
                .build();

        AlumniCommunication saved =
                communicationRepository.save(communication);

        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AlumniCommunicationResponse getCommunication(
            Long communicationId
    ) {
        return mapper.toResponse(findCommunicationById(communicationId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniCommunicationResponse> getAllCommunications() {
        return communicationRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public AlumniCommunicationResponse updateCommunication(
            Long communicationId,
            UpdateCommunicationRequest request
    ) {
        AlumniCommunication communication =
                findCommunicationById(communicationId);

        if (communication.getStatus() == CommunicationStatus.SENT) {
            throw new RuntimeException("Sent communication cannot be edited");
        }

        if (request.getSubject() != null) {
            communication.setSubject(request.getSubject());
        }

        if (request.getMessageBody() != null) {
            communication.setMessageBody(request.getMessageBody());
        }

        if (request.getChannel() != null) {
            communication.setChannel(request.getChannel());
        }

        if (request.getCommunicationType() != null) {
            communication.setCommunicationType(request.getCommunicationType());
        }

        if (request.getTargetAudience() != null) {
            communication.setTargetAudience(request.getTargetAudience());
        }

        if (request.getScheduledAt() != null) {
            communication.setScheduledAt(request.getScheduledAt());
        }

        if (request.getTotalRecipients() != null) {
            communication.setTotalRecipients(request.getTotalRecipients());
        }

        if (request.getDeliveredCount() != null) {
            communication.setDeliveredCount(request.getDeliveredCount());
        }

        if (request.getOpenedCount() != null) {
            communication.setOpenedCount(request.getOpenedCount());
        }

        if (request.getClickedCount() != null) {
            communication.setClickedCount(request.getClickedCount());
        }

        if (request.getStatus() != null) {
            communication.setStatus(request.getStatus());
        }

        AlumniCommunication updated =
                communicationRepository.save(communication);

        return mapper.toResponse(updated);
    }

    @Override
    public AlumniCommunicationResponse scheduleCommunication(
            Long communicationId
    ) {
        AlumniCommunication communication =
                findCommunicationById(communicationId);

        if (communication.getStatus() != CommunicationStatus.DRAFT) {
            throw new RuntimeException("Only draft communication can be scheduled");
        }

        if (communication.getScheduledAt() == null) {
            communication.setScheduledAt(LocalDateTime.now());
        }

        communication.setStatus(CommunicationStatus.SCHEDULED);

        return mapper.toResponse(
                communicationRepository.save(communication)
        );
    }

    @Override
    public AlumniCommunicationResponse sendCommunication(
            Long communicationId,
            SendCommunicationRequest request
    ) {
        AlumniCommunication communication =
                findCommunicationById(communicationId);

        if (communication.getStatus() == CommunicationStatus.SENT) {
            throw new RuntimeException("Communication is already sent");
        }

        if (communication.getStatus() == CommunicationStatus.CANCELLED) {
            throw new RuntimeException("Cancelled communication cannot be sent");
        }

        communication.setStatus(CommunicationStatus.SENT);
        communication.setSentAt(LocalDateTime.now());

        if (request != null) {
            if (request.getTotalRecipients() != null) {
                communication.setTotalRecipients(request.getTotalRecipients());
            }

            if (request.getDeliveredCount() != null) {
                communication.setDeliveredCount(request.getDeliveredCount());
            }
        }

        AlumniCommunication sent =
                communicationRepository.save(communication);

        notificationService.createNotificationsForAlumniCommunity(
                "New alumni communication: " + sent.getSubject(),
                resolveNotificationCategory(sent.getCommunicationType())
        );
        auditLogService.record(
                sent.getSentBy() != null ? sent.getSentBy().getUserId() : null,
                "SEND_ALUMNI_COMMUNICATION",
                "ALUMNI_COMMUNICATION"
        );

        return mapper.toResponse(sent);
    }

    @Override
    public AlumniCommunicationResponse cancelCommunication(
            Long communicationId
    ) {
        AlumniCommunication communication =
                findCommunicationById(communicationId);

        if (communication.getStatus() == CommunicationStatus.SENT) {
            throw new RuntimeException("Sent communication cannot be cancelled");
        }

        communication.setStatus(CommunicationStatus.CANCELLED);

        return mapper.toResponse(
                communicationRepository.save(communication)
        );
    }

    @Override
    public void deleteCommunication(Long communicationId) {
        AlumniCommunication communication =
                findCommunicationById(communicationId);

        if (communication.getStatus() == CommunicationStatus.SENT) {
            throw new RuntimeException("Sent communication cannot be deleted");
        }

        communicationRepository.delete(communication);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniCommunicationResponse> getByStatus(
            CommunicationStatus status
    ) {
        return communicationRepository.findByStatus(status)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniCommunicationResponse> getByType(
            CommunicationType type
    ) {
        return communicationRepository.findByCommunicationType(type)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniCommunicationResponse> getByChannel(
            CommunicationChannel channel
    ) {
        return communicationRepository.findByChannel(channel)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniCommunicationResponse> getBySentBy(Long sentById) {
        return communicationRepository.findBySentBy_UserId(sentById)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    private AlumniCommunication findCommunicationById(
            Long communicationId
    ) {
        return communicationRepository.findById(communicationId)
                .orElseThrow(() -> new RuntimeException(
                        "Alumni communication not found with ID: "
                                + communicationId
                ));
    }

    private NotificationCategory resolveNotificationCategory(
            CommunicationType communicationType
    ) {
        if (communicationType == CommunicationType.EVENT_INVITE) {
            return NotificationCategory.ALUMNI_EVENT;
        }

        if (communicationType == CommunicationType.JOB_ALERT) {
            return NotificationCategory.REHIRE_OPPORTUNITY;
        }

        if (communicationType == CommunicationType.SURVEY_REQUEST) {
            return NotificationCategory.EXIT_INTERVIEW;
        }

        return NotificationCategory.ALUMNI_EVENT;
    }
}
