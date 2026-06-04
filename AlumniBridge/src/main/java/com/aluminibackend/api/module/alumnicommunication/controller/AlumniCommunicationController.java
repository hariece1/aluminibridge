package com.aluminibackend.api.module.alumnicommunication.controller;

import com.aluminibackend.api.module.alumnicommunication.dto.request.CreateCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.request.SendCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.request.UpdateCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.response.AlumniCommunicationResponse;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationChannel;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationStatus;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;
import com.aluminibackend.api.module.alumnicommunication.service.AlumniCommunicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumni-communications")
@RequiredArgsConstructor
public class AlumniCommunicationController {

    private final AlumniCommunicationService communicationService;

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @PostMapping
    public ResponseEntity<AlumniCommunicationResponse> createCommunication(
            @Valid @RequestBody CreateCommunicationRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(communicationService.createCommunication(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @GetMapping
    public ResponseEntity<List<AlumniCommunicationResponse>> getAllCommunications() {
        return ResponseEntity.ok(
                communicationService.getAllCommunications()
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @GetMapping("/{communicationId}")
    public ResponseEntity<AlumniCommunicationResponse> getCommunication(
            @PathVariable Long communicationId
    ) {
        return ResponseEntity.ok(
                communicationService.getCommunication(communicationId)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @PutMapping("/{communicationId}")
    public ResponseEntity<AlumniCommunicationResponse> updateCommunication(
            @PathVariable Long communicationId,
            @Valid @RequestBody UpdateCommunicationRequest request
    ) {
        return ResponseEntity.ok(
                communicationService.updateCommunication(
                        communicationId,
                        request
                )
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @PatchMapping("/{communicationId}/schedule")
    public ResponseEntity<AlumniCommunicationResponse> scheduleCommunication(
            @PathVariable Long communicationId
    ) {
        return ResponseEntity.ok(
                communicationService.scheduleCommunication(communicationId)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @PatchMapping("/{communicationId}/send")
    public ResponseEntity<AlumniCommunicationResponse> sendCommunication(
            @PathVariable Long communicationId,
            @RequestBody(required = false) SendCommunicationRequest request
    ) {
        return ResponseEntity.ok(
                communicationService.sendCommunication(
                        communicationId,
                        request
                )
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @PatchMapping("/{communicationId}/cancel")
    public ResponseEntity<AlumniCommunicationResponse> cancelCommunication(
            @PathVariable Long communicationId
    ) {
        return ResponseEntity.ok(
                communicationService.cancelCommunication(communicationId)
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{communicationId}")
    public ResponseEntity<Void> deleteCommunication(
            @PathVariable Long communicationId
    ) {
        communicationService.deleteCommunication(communicationId);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<AlumniCommunicationResponse>> getByStatus(
            @PathVariable CommunicationStatus status
    ) {
        return ResponseEntity.ok(
                communicationService.getByStatus(status)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @GetMapping("/type/{type}")
    public ResponseEntity<List<AlumniCommunicationResponse>> getByType(
            @PathVariable CommunicationType type
    ) {
        return ResponseEntity.ok(
                communicationService.getByType(type)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @GetMapping("/channel/{channel}")
    public ResponseEntity<List<AlumniCommunicationResponse>> getByChannel(
            @PathVariable CommunicationChannel channel
    ) {
        return ResponseEntity.ok(
                communicationService.getByChannel(channel)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'ALUMNI_RELATIONS')")
    @GetMapping("/sent-by/{sentById}")
    public ResponseEntity<List<AlumniCommunicationResponse>> getBySentBy(
            @PathVariable Long sentById
    ) {
        return ResponseEntity.ok(
                communicationService.getBySentBy(sentById)
        );
    }
}