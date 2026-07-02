package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.response.DashboardResponse;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.SkillRepository;

@ExtendWith(MockitoExtension.class)
class DashboardServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private SkillRepository skillRepository;

    @Mock
    private AllocationRepository allocationRepository;

    @InjectMocks
    private DashboardServiceImpl dashboardService;

    @Test
    void getDashboard_ShouldReturnCounts() {

        when(employeeRepository.count()).thenReturn(10L);
        when(projectRepository.count()).thenReturn(5L);
        when(skillRepository.count()).thenReturn(20L);
        when(allocationRepository.count()).thenReturn(8L);

        when(allocationRepository.countByAllocationStatus("ALLOCATED"))
                .thenReturn(6L);

        when(projectRepository.countByStatus("ACTIVE"))
                .thenReturn(4L);

        DashboardResponse response =
                dashboardService.getDashboard();

        assertEquals(10L, response.getTotalEmployees());
        assertEquals(5L, response.getTotalProjects());
        assertEquals(20L, response.getTotalSkills());
        assertEquals(8L, response.getTotalAllocations());
        assertEquals(6L, response.getAllocatedEmployees());
        assertEquals(4L, response.getActiveProjects());
    }

}