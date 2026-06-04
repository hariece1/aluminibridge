package com.aluminibackend.api.module.alumnicommunication.dto.response;

import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationChannel;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationStatus;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AlumniCommunicationResponse {

    private Long communicationId;

    private String subject;

    private String messageBody;

    private CommunicationChannel channel;

    private CommunicationType communicationType;

    private String targetAudience;

    private Long sentById;

    private String sentByName;

    private LocalDateTime scheduledAt;

    private LocalDateTime sentAt;

    private Integer totalRecipients;

    private Integer deliveredCount;

    private Integer openedCount;

    private Integer clickedCount;

    private CommunicationStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}