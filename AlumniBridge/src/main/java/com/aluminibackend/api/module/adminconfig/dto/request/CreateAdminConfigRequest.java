package com.aluminibackend.api.module.adminconfig.dto.request;

import com.aluminibackend.api.module.adminconfig.enums.AdminConfigType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAdminConfigRequest {

    @NotNull
    private AdminConfigType type;

    @NotBlank
    private String name;

    @NotBlank
    private String configJson;

    @NotNull
    private Long updatedById;

    private Boolean active;
}
