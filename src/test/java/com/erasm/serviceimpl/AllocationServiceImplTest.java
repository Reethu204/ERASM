package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.request.AllocationRequest;
import com.erasm.dto.response.AllocationResponse;
import com.erasm.entity.Allocation;
import com.erasm.entity.Employee;
import com.erasm.entity.Project;
import com.erasm.entity.User;
import com.erasm.exception.BadRequestException;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.AuditLogService;

@ExtendWith(MockitoExtension.class)
class AllocationServiceImplTest {

    @Mock
    private AllocationRepository allocationRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private AllocationServiceImpl allocationService;

    private Employee employee() {

        User user = new User();
        user.setEmail("john@gmail.com");
        user.setFullName("John");

        Employee employee = new Employee();
        employee.setEmployeeId(1L);
        employee.setUser(user);

        return employee;
    }

    private Project project() {

        Project project = new Project();
        project.setProjectId(1L);
        project.setProjectName("ERASM");

        return project;
    }

    private Allocation allocation() {

        Allocation allocation = new Allocation();

        allocation.setAllocationId(1L);
        allocation.setEmployee(employee());
        allocation.setProject(project());
        allocation.setAllocationPercentage(80);
        allocation.setAllocationStatus("ALLOCATED");

        return allocation;
    }

    @Test
    void allocateEmployee_ShouldAllocateSuccessfully() {

        AllocationRequest request = new AllocationRequest();

        request.setEmployeeId(1L);
        request.setProjectId(1L);
        request.setAllocationPercentage(80);
        request.setAllocationStart(LocalDate.now());
        request.setAllocationEnd(LocalDate.now().plusMonths(2));

        when(allocationRepository.existsByEmployeeEmployeeIdAndProjectProjectId(1L,1L))
                .thenReturn(false);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee()));

        when(projectRepository.findById(1L))
                .thenReturn(Optional.of(project()));

        when(allocationRepository.save(any(Allocation.class)))
                .thenAnswer(i->i.getArgument(0));

        AllocationResponse response =
                allocationService.allocateEmployee(request);

        assertEquals("ALLOCATED", response.getAllocationStatus());

        verify(auditLogService).saveLog(anyString(), anyString());
    }

    @Test
    void allocateEmployee_ShouldThrowDuplicate() {

        AllocationRequest request = new AllocationRequest();

        request.setEmployeeId(1L);
        request.setProjectId(1L);
        request.setAllocationPercentage(80);

        when(allocationRepository.existsByEmployeeEmployeeIdAndProjectProjectId(1L,1L))
                .thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                ()->allocationService.allocateEmployee(request));
    }

    @Test
    void allocateEmployee_ShouldThrowBadRequest() {

        AllocationRequest request = new AllocationRequest();

        request.setAllocationPercentage(150);

        assertThrows(BadRequestException.class,
                ()->allocationService.allocateEmployee(request));
    }

    @Test
    void getAllocation_ShouldReturnAllocation() {

        when(allocationRepository.findById(1L))
                .thenReturn(Optional.of(allocation()));

        AllocationResponse response =
                allocationService.getAllocation(1L);

        assertEquals("John", response.getEmployeeName());
    }

    @Test
    void getAllAllocations_ShouldReturnList() {

        when(allocationRepository.findAll())
                .thenReturn(List.of(allocation()));

        List<AllocationResponse> list =
                allocationService.getAllAllocations();

        assertEquals(1, list.size());
    }

    @Test
    void releaseAllocation_ShouldRelease() {

        Allocation allocation = allocation();

        when(allocationRepository.findById(1L))
                .thenReturn(Optional.of(allocation));

        when(allocationRepository.save(any()))
                .thenReturn(allocation);

        allocationService.releaseAllocation(1L);

        assertEquals("RELEASED", allocation.getAllocationStatus());
    }

    @Test
    void deleteAllocation_ShouldDelete() {

        Allocation allocation = allocation();

        when(allocationRepository.findById(1L))
                .thenReturn(Optional.of(allocation));

        allocationService.deleteAllocation(1L);

        verify(allocationRepository).delete(allocation);
    }

    @Test
    void allocateEmployee_EmployeeNotFound() {

        AllocationRequest request = new AllocationRequest();

        request.setEmployeeId(1L);
        request.setProjectId(1L);
        request.setAllocationPercentage(50);

        when(allocationRepository.existsByEmployeeEmployeeIdAndProjectProjectId(1L,1L))
                .thenReturn(false);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                ()->allocationService.allocateEmployee(request));
    }

    @Test
    void allocateEmployee_ProjectNotFound() {

        AllocationRequest request = new AllocationRequest();

        request.setEmployeeId(1L);
        request.setProjectId(1L);
        request.setAllocationPercentage(50);

        when(allocationRepository.existsByEmployeeEmployeeIdAndProjectProjectId(1L,1L))
                .thenReturn(false);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee()));

        when(projectRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                ()->allocationService.allocateEmployee(request));
    }

    @Test
    void getAllocation_NotFound() {

        when(allocationRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                ()->allocationService.getAllocation(1L));
    }

}