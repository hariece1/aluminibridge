package com.aluminibackend.api.module.alumnicommunication.dto.request;

import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationChannel;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateCommunicationRequest {

    @NotBlank(message = "Subject is required")
    private String subject;

    @NotBlank(message = "Message body is required")
    private String messageBody;

    @NotNull(message = "Channel is required")
    private CommunicationChannel channel;

    @NotNull(message = "Communication type is required")
    private CommunicationType communicationType;

    private String targetAudience;

    @NotNull(message = "Sent by ID is required")
    private Long sentById;

    private LocalDateTime scheduledAt;

    private Integer totalRecipients;
}