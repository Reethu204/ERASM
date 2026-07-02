package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.erasm.dto.request.AllocationRequest;
import com.erasm.dto.response.AllocationResponse;
import com.erasm.entity.Allocation;
import com.erasm.entity.Employee;
import com.erasm.entity.Project;
import com.erasm.exception.BadRequestException;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.AllocationService;
import com.erasm.service.AuditLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AllocationServiceImpl implements AllocationService {

    private final AllocationRepository allocationRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final AuditLogService auditLogService;
    private static final Logger logger =
            LoggerFactory.getLogger(AllocationServiceImpl.class);
    public AllocationServiceImpl(
            AllocationRepository allocationRepository,
            EmployeeRepository employeeRepository,
            ProjectRepository projectRepository,
            AuditLogService auditLogService) {

        this.allocationRepository = allocationRepository;
        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.auditLogService = auditLogService;
    }
    @Override
    public AllocationResponse allocateEmployee(AllocationRequest request) {

        if (request.getAllocationPercentage() < 1
                || request.getAllocationPercentage() > 100) {

            throw new BadRequestException(
                    "Allocation percentage must be between 1 and 100.");
        }

        if (allocationRepository.existsByEmployeeEmployeeIdAndProjectProjectId(
                request.getEmployeeId(),
                request.getProjectId())) {

            throw new DuplicateResourceException(
                    "Employee is already allocated to this project.");
        }

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found."));

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found."));

        Allocation allocation = new Allocation();

        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationPercentage(request.getAllocationPercentage());
        allocation.setAllocationStart(request.getAllocationStart());
        allocation.setAllocationEnd(request.getAllocationEnd());
        allocation.setAllocationStatus("ALLOCATED");

        allocation = allocationRepository.save(allocation);
        logger.info("Employee allocated successfully to project: {}",
                project.getProjectName());
        auditLogService.saveLog(
                "Employee Allocated",
                employee.getUser().getEmail());

        return mapToResponse(allocation);
    }

    @Override
    public AllocationResponse updateAllocation(Long allocationId,
                                               AllocationRequest request) {

        Allocation allocation = allocationRepository.findById(allocationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Allocation not found."));

        if (request.getAllocationPercentage() < 1
                || request.getAllocationPercentage() > 100) {

            throw new BadRequestException(
                    "Allocation percentage must be between 1 and 100.");
        }

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found."));

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found."));

        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationPercentage(request.getAllocationPercentage());
        allocation.setAllocationStart(request.getAllocationStart());
        allocation.setAllocationEnd(request.getAllocationEnd());
        allocation.setAllocationStatus("ALLOCATED");

        allocation = allocationRepository.save(allocation);
        logger.info("Allocation updated successfully. Allocation Id: {}",
                allocation.getAllocationId());
        auditLogService.saveLog(
                "Allocation Updated",
                employee.getUser().getEmail());

        return mapToResponse(allocation);
    }

    @Override
    public void deleteAllocation(Long allocationId) {

        Allocation allocation = allocationRepository.findById(allocationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Allocation not found."));
        auditLogService.saveLog(
                "Allocation Deleted",
                allocation.getEmployee().getUser().getEmail());
        logger.info("Allocation deleted successfully. Allocation Id: {}",
                allocationId);
        allocationRepository.delete(allocation);
    }

    @Override
    public AllocationResponse getAllocation(Long allocationId) {

        Allocation allocation = allocationRepository.findById(allocationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Allocation not found."));
        logger.info("Fetching allocation. Allocation Id: {}",
                allocationId);
        return mapToResponse(allocation);
    }
    @Override
    public AllocationResponse reallocateEmployee(
            Long allocationId,
            AllocationRequest request) {

        Allocation allocation = allocationRepository.findById(allocationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Allocation not found."));

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found."));

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found."));

        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationPercentage(request.getAllocationPercentage());
        allocation.setAllocationStart(request.getAllocationStart());
        allocation.setAllocationEnd(request.getAllocationEnd());
        allocation.setAllocationStatus("ALLOCATED");

        allocation = allocationRepository.save(allocation);
        logger.info("Employee reallocated successfully. Allocation Id: {}",
                allocation.getAllocationId());

        auditLogService.saveLog(
                "Employee Reallocated",
                employee.getUser().getEmail());

        return mapToResponse(allocation);
    }
    @Override
    public void releaseAllocation(Long allocationId) {

        Allocation allocation = allocationRepository.findById(allocationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Allocation not found."));

        allocation.setAllocationStatus("RELEASED");

        allocationRepository.save(allocation);
        logger.info("Allocation released successfully. Allocation Id: {}",
                allocation.getAllocationId());

        auditLogService.saveLog(
                "Allocation Released",
                allocation.getEmployee().getUser().getEmail());
    }
    @Override
    public List<AllocationResponse> getAllAllocations() {

        return allocationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private AllocationResponse mapToResponse(Allocation allocation) {

        AllocationResponse response = new AllocationResponse();

        response.setAllocationId(allocation.getAllocationId());
        response.setEmployeeName(
                allocation.getEmployee().getUser().getFullName());
        response.setProjectName(
                allocation.getProject().getProjectName());
        response.setAllocationPercentage(
                allocation.getAllocationPercentage());
        response.setAllocationStart(
                allocation.getAllocationStart());
        response.setAllocationEnd(
                allocation.getAllocationEnd());
        response.setAllocationStatus(
                allocation.getAllocationStatus());
        logger.info("Fetching all allocations.");
        return response;
    }
}
//Allocation module completed