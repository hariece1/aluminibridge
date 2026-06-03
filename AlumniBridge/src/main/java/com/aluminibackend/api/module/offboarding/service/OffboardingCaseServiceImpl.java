package com.aluminibackend.api.module.offboarding.service;

import com.aluminibackend.api.module.offboarding.dto.request.CreateOffboardingCaseRequest;
import com.aluminibackend.api.module.offboarding.dto.request.UpdateOffboardingCaseRequest;
import com.aluminibackend.api.module.offboarding.dto.response.OffboardingCaseResponse;
import com.aluminibackend.api.module.offboarding.entity.OffboardingCase;
import com.aluminibackend.api.module.offboarding.enums.OffboardingStatus;
import com.aluminibackend.api.module.offboarding.mapper.OffboardingCaseMapper;
import com.aluminibackend.api.module.offboarding.repository.OffboardingCaseRepository;
import com.aluminibackend.api.module.user.entity.User;
import com.aluminibackend.api.module.user.enums.UserRole;
import com.aluminibackend.api.module.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OffboardingCaseServiceImpl implements OffboardingCaseService {

    private final OffboardingCaseRepository offboardingCaseRepository;
    private final UserRepository userRepository;
    private final OffboardingCaseMapper offboardingCaseMapper;

    @Override
    public OffboardingCaseResponse createCase(CreateOffboardingCaseRequest request) {

        if (offboardingCaseRepository.existsByEmployee_UserIdAndStatusNot(
                request.getEmployeeId(),
                OffboardingStatus.COMPLETED
        )) {
            throw new RuntimeException("Active offboarding case already exists for this employee");
        }

        User employee = userRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        User hrbpOwner = userRepository.findById(request.getHrbpOwnerId())
                .orElseThrow(() -> new RuntimeException("HRBP owner not found"));

        if (hrbpOwner.getRole() != UserRole.HRBP && hrbpOwner.getRole() != UserRole.ADMIN) {
            throw new RuntimeException("HRBP owner must have HRBP or ADMIN role");
        }

        OffboardingCase offboardingCase = OffboardingCase.builder()
                .employee(employee)
                .departureType(request.getDepartureType())
                .lastWorkingDate(request.getLastWorkingDate())
                .hrbpOwner(hrbpOwner)
                .status(OffboardingStatus.INITIATED)
                .build();

        OffboardingCase savedCase = offboardingCaseRepository.save(offboardingCase);

        return offboardingCaseMapper.toResponse(savedCase);
    }

    @Override
    public OffboardingCaseResponse getCaseById(Long caseId) {
        return offboardingCaseMapper.toResponse(findCaseById(caseId));
    }

    @Override
    public List<OffboardingCaseResponse> getAllCases() {
        return offboardingCaseRepository.findAll()
                .stream()
                .map(offboardingCaseMapper::toResponse)
                .toList();
    }

    @Override
    public List<OffboardingCaseResponse> getCasesByEmployee(Long employeeId) {
        return offboardingCaseRepository.findByEmployee_UserId(employeeId)
                .stream()
                .map(offboardingCaseMapper::toResponse)
                .toList();
    }

    @Override
    public List<OffboardingCaseResponse> getCasesByHrbpOwner(Long hrbpOwnerId) {
        return offboardingCaseRepository.findByHrbpOwner_UserId(hrbpOwnerId)
                .stream()
                .map(offboardingCaseMapper::toResponse)
                .toList();
    }

    @Override
    public List<OffboardingCaseResponse> getCasesByStatus(OffboardingStatus status) {
        return offboardingCaseRepository.findByStatus(status)
                .stream()
                .map(offboardingCaseMapper::toResponse)
                .toList();
    }

    @Override
    public OffboardingCaseResponse updateCase(
            Long caseId,
            UpdateOffboardingCaseRequest request
    ) {
        OffboardingCase offboardingCase = findCaseById(caseId);

        if (request.getDepartureType() != null) {
            offboardingCase.setDepartureType(request.getDepartureType());
        }

        if (request.getLastWorkingDate() != null) {
            offboardingCase.setLastWorkingDate(request.getLastWorkingDate());
        }

        if (request.getHrbpOwnerId() != null) {
            User hrbpOwner = userRepository.findById(request.getHrbpOwnerId())
                    .orElseThrow(() -> new RuntimeException("HRBP owner not found"));

            if (hrbpOwner.getRole() != UserRole.HRBP && hrbpOwner.getRole() != UserRole.ADMIN) {
                throw new RuntimeException("HRBP owner must have HRBP or ADMIN role");
            }

            offboardingCase.setHrbpOwner(hrbpOwner);
        }

        if (request.getStatus() != null) {
            offboardingCase.setStatus(request.getStatus());
        }

        OffboardingCase updatedCase = offboardingCaseRepository.save(offboardingCase);

        return offboardingCaseMapper.toResponse(updatedCase);
    }

    @Override
    public OffboardingCaseResponse updateStatus(Long caseId, OffboardingStatus status) {
        OffboardingCase offboardingCase = findCaseById(caseId);
        offboardingCase.setStatus(status);

        OffboardingCase updatedCase = offboardingCaseRepository.save(offboardingCase);

        return offboardingCaseMapper.toResponse(updatedCase);
    }

    @Override
    public void deleteCase(Long caseId) {
        OffboardingCase offboardingCase = findCaseById(caseId);
        offboardingCaseRepository.delete(offboardingCase);
    }

    private OffboardingCase findCaseById(Long caseId) {
        return offboardingCaseRepository.findById(caseId)
                .orElseThrow(() -> new RuntimeException("Offboarding case not found with ID: " + caseId));
    }
}