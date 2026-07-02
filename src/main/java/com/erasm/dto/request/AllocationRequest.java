package com.erasm.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AllocationRequest {


    @NotNull(message = "Employee id is required")
    private Long employeeId;


    @NotNull(message = "Project id is required")
    private Long projectId;


    @NotNull(message = "Allocation percentage is required")
    @Min(value = 1, message = "Allocation must be at least 1%")
    @Max(value = 100, message = "Allocation cannot exceed 100%")
    private Integer allocationPercentage;


    @NotNull(message = "Allocation start date is required")
    private LocalDate allocationStart;


    @NotNull(message = "Allocation end date is required")
    private LocalDate allocationEnd;



    public AllocationRequest() {
    }



    public AllocationRequest(Long employeeId, Long projectId,
                             Integer allocationPercentage,
                             LocalDate allocationStart,
                             LocalDate allocationEnd) {

        this.employeeId = employeeId;
        this.projectId = projectId;
        this.allocationPercentage = allocationPercentage;
        this.allocationStart = allocationStart;
        this.allocationEnd = allocationEnd;
    }



    public Long getEmployeeId() {
        return employeeId;
    }


    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }



    public Long getProjectId() {
        return projectId;
    }


    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }



    public Integer getAllocationPercentage() {
        return allocationPercentage;
    }


    public void setAllocationPercentage(Integer allocationPercentage) {
        this.allocationPercentage = allocationPercentage;
    }



    public LocalDate getAllocationStart() {
        return allocationStart;
    }


    public void setAllocationStart(LocalDate allocationStart) {
        this.allocationStart = allocationStart;
    }



    public LocalDate getAllocationEnd() {
        return allocationEnd;
    }


    public void setAllocationEnd(LocalDate allocationEnd) {
        this.allocationEnd = allocationEnd;
    }

}