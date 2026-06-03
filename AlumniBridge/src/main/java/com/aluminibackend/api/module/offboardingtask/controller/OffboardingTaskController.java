package com.aluminibackend.api.module.offboardingtask.controller;

import com.aluminibackend.api.module.offboardingtask.dto.request.CreateOffboardingTaskRequest;
import com.aluminibackend.api.module.offboardingtask.service.OffboardingTaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/offboarding-tasks")
@RequiredArgsConstructor
public class OffboardingTaskController {

    private final OffboardingTaskService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','HRBP')")
    public ResponseEntity<?> create(
            @RequestBody
            @Valid
            CreateOffboardingTaskRequest request
    ) {
        return ResponseEntity.ok(
                service.createTask(request)
        );
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<?> get(
            @PathVariable Long taskId
    ) {
        return ResponseEntity.ok(
                service.getTask(taskId)
        );
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<?> getByCase(
            @PathVariable Long caseId
    ) {
        return ResponseEntity.ok(
                service.getTasksByCase(caseId)
        );
    }

    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<?> complete(
            @PathVariable Long taskId
    ) {
        return ResponseEntity.ok(
                service.markCompleted(taskId)
        );
    }

    @DeleteMapping("/{taskId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(
            @PathVariable Long taskId
    ) {

        service.deleteTask(taskId);

        return ResponseEntity.noContent()
                .build();
    }
}