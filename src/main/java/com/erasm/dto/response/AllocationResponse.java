package com.erasm.dto.response;

import java.time.LocalDate;

public class AllocationResponse {

    private Long allocationId;
    private String employeeName;
    private String projectName;
    private Integer allocationPercentage;
    private LocalDate allocationStart;
    private LocalDate allocationEnd;
    private String allocationStatus;

    public AllocationResponse() {
    }

    public AllocationResponse(Long allocationId, String employeeName,
                              String projectName, Integer allocationPercentage,
                              LocalDate allocationStart,
                              LocalDate allocationEnd,
                              String allocationStatus) {

        this.allocationId = allocationId;
        this.employeeName = employeeName;
        this.projectName = projectName;
        this.allocationPercentage = allocationPercentage;
        this.allocationStart = allocationStart;
        this.allocationEnd = allocationEnd;
        this.allocationStatus = allocationStatus;
    }

    public Long getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(Long allocationId) {
        this.allocationId = allocationId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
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

    public String getAllocationStatus() {
        return allocationStatus;
    }

    public void setAllocationStatus(String allocationStatus) {
        this.allocationStatus = allocationStatus;
    }
}