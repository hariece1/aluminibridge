package com.aluminibackend.api.module.audit.mapper;

import com.aluminibackend.api.module.audit.dto.response.AuditLogResponse;
import com.aluminibackend.api.module.audit.entity.AuditLog;
import org.springframework.stereotype.Component;

@Component
public class AuditLogMapper {

    public AuditLogResponse toResponse(AuditLog auditLog) {
        return AuditLogResponse.builder()
                .auditId(auditLog.getAuditId())
                .userId(auditLog.getUser() != null ? auditLog.getUser().getUserId() : null)
                .userName(auditLog.getUser() != null ? auditLog.getUser().getName() : null)
                .action(auditLog.getAction())
                .module(auditLog.getModule())
                .timestamp(auditLog.getTimestamp())
                .build();
    }
}
