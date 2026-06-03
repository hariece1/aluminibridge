package com.aluminibackend.api.module.exitinterview.repository;

import com.aluminibackend.api.module.exitinterview.entity.ExitInterview;
import com.aluminibackend.api.module.exitinterview.enums.ExitInterviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExitInterviewRepository extends JpaRepository<ExitInterview, Long> {

    Optional<ExitInterview> findByOffboardingCase_CaseId(Long caseId);

    boolean existsByOffboardingCase_CaseId(Long caseId);

    List<ExitInterview> findByEmployee_UserId(Long employeeId);

    List<ExitInterview> findByInterviewer_UserId(Long interviewerId);

    List<ExitInterview> findByStatus(ExitInterviewStatus status);
}