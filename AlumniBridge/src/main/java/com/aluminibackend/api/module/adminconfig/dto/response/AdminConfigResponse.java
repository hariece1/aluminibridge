package com.aluminibackend.api.module.adminconfig.dto.response;

import com.aluminibackend.api.module.adminconfig.enums.AdminConfigType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AdminConfigResponse {

    private Long configId;

    private AdminConfigType type;

    private String name;

    private String configJson;

    private Long updatedById;

    private String updatedByName;

    private Boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
