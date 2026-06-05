package com.aluminibackend.api.module.adminconfig.dto.request;

import com.aluminibackend.api.module.adminconfig.enums.AdminConfigType;
import lombok.Data;

@Data
public class UpdateAdminConfigRequest {

    private AdminConfigType type;

    private String name;

    private String configJson;

    private Long updatedById;

    private Boolean active;
}
