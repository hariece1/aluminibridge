package com.aluminibackend.api.module.audit.service;

import com.aluminibackend.api.module.audit.dto.response.AuditLogResponse;

import java.util.List;

public interface AuditLogService {

    void record(Long userId, String action, String module);

    List<AuditLogResponse> getAllLogs();

    List<AuditLogResponse> getLogsByUser(Long userId);

    List<AuditLogResponse> getLogsByModule(String module);
}
