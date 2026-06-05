package com.aluminibackend.api.module.adminconfig.service;

import com.aluminibackend.api.module.adminconfig.dto.request.CreateAdminConfigRequest;
import com.aluminibackend.api.module.adminconfig.dto.request.UpdateAdminConfigRequest;
import com.aluminibackend.api.module.adminconfig.dto.response.AdminConfigResponse;
import com.aluminibackend.api.module.adminconfig.enums.AdminConfigType;

import java.util.List;

public interface AdminConfigService {

    AdminConfigResponse createConfig(CreateAdminConfigRequest request);

    AdminConfigResponse getConfig(Long configId);

    List<AdminConfigResponse> getAllConfigs();

    List<AdminConfigResponse> getConfigsByType(AdminConfigType type);

    List<AdminConfigResponse> getActiveConfigs();

    AdminConfigResponse updateConfig(Long configId, UpdateAdminConfigRequest request);

    void deleteConfig(Long configId);
}
