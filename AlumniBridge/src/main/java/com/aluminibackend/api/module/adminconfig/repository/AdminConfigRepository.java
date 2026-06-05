package com.aluminibackend.api.module.adminconfig.repository;

import com.aluminibackend.api.module.adminconfig.entity.AdminConfig;
import com.aluminibackend.api.module.adminconfig.enums.AdminConfigType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdminConfigRepository extends JpaRepository<AdminConfig, Long> {

    List<AdminConfig> findByType(AdminConfigType type);

    List<AdminConfig> findByActive(Boolean active);
}
