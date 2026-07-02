package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.erasm.dto.response.ReportResponse;
import com.erasm.entity.Allocation;
import com.erasm.repository.AllocationRepository;
import com.erasm.service.ReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ReportServiceImpl implements ReportService {

    private final AllocationRepository allocationRepository;
    private static final Logger logger =
            LoggerFactory.getLogger(ReportServiceImpl.class);
    public ReportServiceImpl(AllocationRepository allocationRepository) {
        this.allocationRepository = allocationRepository;
    }

    @Override
    public List<ReportResponse> getAllocationReport() {
    	logger.info("Generating allocation report.");
    	logger.info("Allocation report generated successfully.");
        return allocationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReportResponse mapToResponse(Allocation allocation) {

        ReportResponse response = new ReportResponse();

        response.setEmployeeName(
                allocation.getEmployee().getUser().getFullName());

        response.setProjectName(
                allocation.getProject().getProjectName());

        response.setAllocationPercentage(
                allocation.getAllocationPercentage());

        response.setProjectStatus(
                allocation.getProject().getStatus());

        response.setBudget(
                allocation.getProject().getBudget());

        return response;
    }
}
//Reporting module completed