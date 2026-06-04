package com.aluminibackend.api.module.alumnicommunication.dto.request;

import lombok.Data;

@Data
public class SendCommunicationRequest {

    private Integer totalRecipients;

    private Integer deliveredCount;
}