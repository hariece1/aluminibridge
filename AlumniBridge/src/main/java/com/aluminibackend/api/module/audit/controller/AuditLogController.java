package com.aluminibackend.api.module.audit.controller;

import com.aluminibackend.api.module.audit.dto.response.AuditLogResponse;
import com.aluminibackend.api.module.audit.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<AuditLogResponse>> getAllLogs() {
        return ResponseEntity.ok(auditLogService.getAllLogs());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AuditLogResponse>> getLogsByUser(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(auditLogService.getLogsByUser(userId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/module/{module}")
    public ResponseEntity<List<AuditLogResponse>> getLogsByModule(
            @PathVariable String module
    ) {
        return ResponseEntity.ok(auditLogService.getLogsByModule(module));
    }
}
