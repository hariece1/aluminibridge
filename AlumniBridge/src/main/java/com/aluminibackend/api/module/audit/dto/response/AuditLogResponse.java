package com.aluminibackend.api.module.audit.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AuditLogResponse {

    private Long auditId;

    private Long userId;

    private String userName;

    private String action;

    private String module;

    private LocalDateTime timestamp;
}
