package com.aluminibackend.api.module.adminconfig.mapper;

import com.aluminibackend.api.module.adminconfig.dto.response.AdminConfigResponse;
import com.aluminibackend.api.module.adminconfig.entity.AdminConfig;
import org.springframework.stereotype.Component;

@Component
public class AdminConfigMapper {

    public AdminConfigResponse toResponse(AdminConfig config) {
        return AdminConfigResponse.builder()
                .configId(config.getConfigId())
                .type(config.getType())
                .name(config.getName())
                .configJson(config.getConfigJson())
                .updatedById(config.getUpdatedBy() != null ? config.getUpdatedBy().getUserId() : null)
                .updatedByName(config.getUpdatedBy() != null ? config.getUpdatedBy().getName() : null)
                .active(config.getActive())
                .createdAt(config.getCreatedAt())
                .updatedAt(config.getUpdatedAt())
                .build();
    }
}
