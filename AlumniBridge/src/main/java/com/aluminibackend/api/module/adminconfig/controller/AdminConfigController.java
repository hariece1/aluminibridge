package com.aluminibackend.api.module.adminconfig.controller;

import com.aluminibackend.api.module.adminconfig.dto.request.CreateAdminConfigRequest;
import com.aluminibackend.api.module.adminconfig.dto.request.UpdateAdminConfigRequest;
import com.aluminibackend.api.module.adminconfig.dto.response.AdminConfigResponse;
import com.aluminibackend.api.module.adminconfig.enums.AdminConfigType;
import com.aluminibackend.api.module.adminconfig.service.AdminConfigService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin-configs")
@RequiredArgsConstructor
public class AdminConfigController {

    private final AdminConfigService adminConfigService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<AdminConfigResponse> createConfig(
            @Valid @RequestBody CreateAdminConfigRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(adminConfigService.createConfig(request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<AdminConfigResponse>> getAllConfigs() {
        return ResponseEntity.ok(adminConfigService.getAllConfigs());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{configId}")
    public ResponseEntity<AdminConfigResponse> getConfig(@PathVariable Long configId) {
        return ResponseEntity.ok(adminConfigService.getConfig(configId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/type/{type}")
    public ResponseEntity<List<AdminConfigResponse>> getConfigsByType(
            @PathVariable AdminConfigType type
    ) {
        return ResponseEntity.ok(adminConfigService.getConfigsByType(type));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/active")
    public ResponseEntity<List<AdminConfigResponse>> getActiveConfigs() {
        return ResponseEntity.ok(adminConfigService.getActiveConfigs());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{configId}")
    public ResponseEntity<AdminConfigResponse> updateConfig(
            @PathVariable Long configId,
            @Valid @RequestBody UpdateAdminConfigRequest request
    ) {
        return ResponseEntity.ok(adminConfigService.updateConfig(configId, request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{configId}")
    public ResponseEntity<Void> deleteConfig(@PathVariable Long configId) {
        adminConfigService.deleteConfig(configId);
        return ResponseEntity.noContent().build();
    }
}
