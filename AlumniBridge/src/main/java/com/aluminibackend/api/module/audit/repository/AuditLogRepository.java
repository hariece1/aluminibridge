package com.aluminibackend.api.module.audit.repository;

import com.aluminibackend.api.module.audit.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByUser_UserId(Long userId);

    List<AuditLog> findByModule(String module);
}
