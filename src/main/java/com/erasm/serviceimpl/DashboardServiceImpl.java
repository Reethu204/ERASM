package com.erasm.serviceimpl;

import org.springframework.stereotype.Service;

import com.erasm.dto.response.DashboardResponse;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.service.DashboardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final SkillRepository skillRepository;
    private final AllocationRepository allocationRepository;
    private static final Logger logger =
            LoggerFactory.getLogger(DashboardServiceImpl.class);

    public DashboardServiceImpl(
            EmployeeRepository employeeRepository,
            ProjectRepository projectRepository,
            SkillRepository skillRepository,
            AllocationRepository allocationRepository) {

        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.skillRepository = skillRepository;
        this.allocationRepository = allocationRepository;
    }

    @Override
    public DashboardResponse getDashboard() {

        logger.info("Fetching dashboard statistics.");

        Long totalEmployees = employeeRepository.count();
        Long totalProjects = projectRepository.count();
        Long totalSkills = skillRepository.count();
        Long totalAllocations = allocationRepository.count();

        Long allocatedEmployees =
                allocationRepository.countByAllocationStatus("ALLOCATED");

        Long availableEmployees =
                totalEmployees - allocatedEmployees;

        Long activeProjects =
                projectRepository.countByStatus("ACTIVE");

        Double utilization = 0.0;

        if (totalEmployees > 0) {

            utilization =
                    (allocatedEmployees.doubleValue()
                            / totalEmployees.doubleValue()) * 100;
        }

        logger.info(
                "Dashboard Loaded -> Employees: {}, Projects: {}, Skills: {}, Allocations: {}, Utilization: {}%",
                totalEmployees,
                totalProjects,
                totalSkills,
                totalAllocations,
                utilization);

        return new DashboardResponse(

                totalEmployees,
                totalProjects,
                totalSkills,
                totalAllocations,
                allocatedEmployees,
                availableEmployees,
                activeProjects,
                utilization
        );
    }
}