package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.response.ReportResponse;
import com.erasm.entity.Allocation;
import com.erasm.entity.Employee;
import com.erasm.entity.Project;
import com.erasm.entity.User;
import com.erasm.repository.AllocationRepository;

@ExtendWith(MockitoExtension.class)
class ReportServiceImplTest {

    @Mock
    private AllocationRepository allocationRepository;

    @InjectMocks
    private ReportServiceImpl reportService;

    @Test
    void getAllocationReport_ShouldReturnReport() {

        User user = new User();
        user.setFullName("John");

        Employee employee = new Employee();
        employee.setUser(user);

        Project project = new Project();
        project.setProjectName("ERASM");
        project.setStatus("ACTIVE");
        project.setBudget(BigDecimal.valueOf(500000));

        Allocation allocation = new Allocation();
        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationPercentage(75);

        when(allocationRepository.findAll())
                .thenReturn(List.of(allocation));

        List<ReportResponse> list =
                reportService.getAllocationReport();

        assertEquals(1, list.size());
        assertEquals("John", list.get(0).getEmployeeName());
        assertEquals("ERASM", list.get(0).getProjectName());
    }

}