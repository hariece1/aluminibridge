package com.aluminibackend.api.module.alumnireport.service;

import com.aluminibackend.api.module.alumnireport.dto.request.CreateAlumniReportRequest;
import com.aluminibackend.api.module.alumnireport.dto.response.AlumniReportResponse;
import com.aluminibackend.api.module.alumnireport.entity.AlumniReport;
import com.aluminibackend.api.module.alumnireport.enums.ReportMetric;
import com.aluminibackend.api.module.alumnireport.enums.ReportScope;
import com.aluminibackend.api.module.alumnireport.mapper.AlumniReportMapper;
import com.aluminibackend.api.module.alumnireport.repository.AlumniReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AlumniReportServiceImpl implements AlumniReportService {

    private final AlumniReportRepository reportRepository;
    private final AlumniReportMapper mapper;

    @Override
    public AlumniReportResponse createReport(CreateAlumniReportRequest request) {

        AlumniReport report = AlumniReport.builder()
                .scope(request.getScope())
                .metric(request.getMetric())
                .metricValue(request.getMetricValue())
                .build();

        return mapper.toResponse(reportRepository.save(report));
    }

    @Override
    @Transactional(readOnly = true)
    public AlumniReportResponse getReportById(Long reportId) {
        return mapper.toResponse(findReportById(reportId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniReportResponse> getAllReports() {
        return reportRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniReportResponse> getReportsByScope(ReportScope scope) {
        return reportRepository.findByScope(scope)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlumniReportResponse> getReportsByMetric(ReportMetric metric) {
        return reportRepository.findByMetric(metric)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public void deleteReport(Long reportId) {
        AlumniReport report = findReportById(reportId);
        reportRepository.delete(report);
    }

    private AlumniReport findReportById(Long reportId) {
        return reportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException(
                        "Alumni report not found with ID: " + reportId
                ));
    }
}