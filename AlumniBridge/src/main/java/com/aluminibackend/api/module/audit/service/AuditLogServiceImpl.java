package com.aluminibackend.api.module.audit.service;

import com.aluminibackend.api.module.audit.dto.response.AuditLogResponse;
import com.aluminibackend.api.module.audit.entity.AuditLog;
import com.aluminibackend.api.module.audit.mapper.AuditLogMapper;
import com.aluminibackend.api.module.audit.repository.AuditLogRepository;
import com.aluminibackend.api.module.user.entity.User;
import com.aluminibackend.api.module.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final UserRepository userRepository;
    private final AuditLogMapper mapper;

    @Override
    public void record(Long userId, String action, String module) {
        User user = userId != null
                ? userRepository.findById(userId).orElse(null)
                : null;

        AuditLog auditLog = AuditLog.builder()
                .user(user)
                .action(action)
                .module(module)
                .build();

        auditLogRepository.save(auditLog);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogResponse> getAllLogs() {
        return auditLogRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogResponse> getLogsByUser(Long userId) {
        return auditLogRepository.findByUser_UserId(userId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogResponse> getLogsByModule(String module) {
        return auditLogRepository.findByModule(module)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
