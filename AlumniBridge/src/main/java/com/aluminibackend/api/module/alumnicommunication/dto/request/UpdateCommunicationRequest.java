package com.aluminibackend.api.module.alumnicommunication.dto.request;

import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationChannel;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationStatus;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateCommunicationRequest {

    private String subject;

    private String messageBody;

    private CommunicationChannel channel;

    private CommunicationType communicationType;

    private String targetAudience;

    private LocalDateTime scheduledAt;

    private Integer totalRecipients;

    private Integer deliveredCount;

    private Integer openedCount;

    private Integer clickedCount;

    private CommunicationStatus status;
}