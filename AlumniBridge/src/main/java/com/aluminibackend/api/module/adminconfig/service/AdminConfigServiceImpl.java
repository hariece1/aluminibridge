package com.aluminibackend.api.module.adminconfig.service;

import com.aluminibackend.api.module.adminconfig.dto.request.CreateAdminConfigRequest;
import com.aluminibackend.api.module.adminconfig.dto.request.UpdateAdminConfigRequest;
import com.aluminibackend.api.module.adminconfig.dto.response.AdminConfigResponse;
import com.aluminibackend.api.module.adminconfig.entity.AdminConfig;
import com.aluminibackend.api.module.adminconfig.enums.AdminConfigType;
import com.aluminibackend.api.module.adminconfig.mapper.AdminConfigMapper;
import com.aluminibackend.api.module.adminconfig.repository.AdminConfigRepository;
import com.aluminibackend.api.module.audit.service.AuditLogService;
import com.aluminibackend.api.module.user.entity.User;
import com.aluminibackend.api.module.user.enums.UserRole;
import com.aluminibackend.api.module.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminConfigServiceImpl implements AdminConfigService {

    private final AdminConfigRepository adminConfigRepository;
    private final UserRepository userRepository;
    private final AdminConfigMapper mapper;
    private final AuditLogService auditLogService;

    @Override
    public AdminConfigResponse createConfig(CreateAdminConfigRequest request) {
        User updatedBy = getAdmin(request.getUpdatedById());

        AdminConfig config = AdminConfig.builder()
                .type(request.getType())
                .name(request.getName())
                .configJson(request.getConfigJson())
                .updatedBy(updatedBy)
                .active(request.getActive() != null ? request.getActive() : true)
                .build();

        AdminConfig saved = adminConfigRepository.save(config);
        auditLogService.record(updatedBy.getUserId(), "CREATE_ADMIN_CONFIG", "ADMIN_CONFIG");

        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AdminConfigResponse getConfig(Long configId) {
        return mapper.toResponse(findConfig(configId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminConfigResponse> getAllConfigs() {
        return adminConfigRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminConfigResponse> getConfigsByType(AdminConfigType type) {
        return adminConfigRepository.findByType(type)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminConfigResponse> getActiveConfigs() {
        return adminConfigRepository.findByActive(true)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public AdminConfigResponse updateConfig(Long configId, UpdateAdminConfigRequest request) {
        AdminConfig config = findConfig(configId);
        User updatedBy = request.getUpdatedById() != null
                ? getAdmin(request.getUpdatedById())
                : config.getUpdatedBy();

        if (request.getType() != null) {
            config.setType(request.getType());
        }

        if (request.getName() != null) {
            config.setName(request.getName());
        }

        if (request.getConfigJson() != null) {
            config.setConfigJson(request.getConfigJson());
        }

        if (request.getActive() != null) {
            config.setActive(request.getActive());
        }

        config.setUpdatedBy(updatedBy);
        AdminConfig saved = adminConfigRepository.save(config);

        auditLogService.record(
                updatedBy != null ? updatedBy.getUserId() : null,
                "UPDATE_ADMIN_CONFIG",
                "ADMIN_CONFIG"
        );

        return mapper.toResponse(saved);
    }

    @Override
    public void deleteConfig(Long configId) {
        AdminConfig config = findConfig(configId);
        Long userId = config.getUpdatedBy() != null ? config.getUpdatedBy().getUserId() : null;
        adminConfigRepository.delete(config);
        auditLogService.record(userId, "DELETE_ADMIN_CONFIG", "ADMIN_CONFIG");
    }

    private AdminConfig findConfig(Long configId) {
        return adminConfigRepository.findById(configId)
                .orElseThrow(() -> new RuntimeException("Admin config not found with ID: " + configId));
    }

    private User getAdmin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Admin user not found"));

        if (user.getRole() != UserRole.ADMIN) {
            throw new RuntimeException("Only ADMIN can update system configuration");
        }

        return user;
    }
}
