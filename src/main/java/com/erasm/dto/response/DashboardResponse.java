package com.erasm.dto.response;

public class DashboardResponse {

    private Long totalEmployees;
    private Long totalProjects;
    private Long totalSkills;
    private Long totalAllocations;

    private Long allocatedEmployees;
    private Long availableEmployees;
    private Long activeProjects;
    private Double utilizationPercentage;

    public DashboardResponse() {
    }

    public DashboardResponse(
            Long totalEmployees,
            Long totalProjects,
            Long totalSkills,
            Long totalAllocations,
            Long allocatedEmployees,
            Long availableEmployees,
            Long activeProjects,
            Double utilizationPercentage) {

        this.totalEmployees = totalEmployees;
        this.totalProjects = totalProjects;
        this.totalSkills = totalSkills;
        this.totalAllocations = totalAllocations;
        this.allocatedEmployees = allocatedEmployees;
        this.availableEmployees = availableEmployees;
        this.activeProjects = activeProjects;
        this.utilizationPercentage = utilizationPercentage;
    }

    public Long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(Long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public Long getTotalProjects() {
        return totalProjects;
    }

    public void setTotalProjects(Long totalProjects) {
        this.totalProjects = totalProjects;
    }

    public Long getTotalSkills() {
        return totalSkills;
    }

    public void setTotalSkills(Long totalSkills) {
        this.totalSkills = totalSkills;
    }

    public Long getTotalAllocations() {
        return totalAllocations;
    }

    public void setTotalAllocations(Long totalAllocations) {
        this.totalAllocations = totalAllocations;
    }

    public Long getAllocatedEmployees() {
        return allocatedEmployees;
    }

    public void setAllocatedEmployees(Long allocatedEmployees) {
        this.allocatedEmployees = allocatedEmployees;
    }

    public Long getAvailableEmployees() {
        return availableEmployees;
    }

    public void setAvailableEmployees(Long availableEmployees) {
        this.availableEmployees = availableEmployees;
    }

    public Long getActiveProjects() {
        return activeProjects;
    }

    public void setActiveProjects(Long activeProjects) {
        this.activeProjects = activeProjects;
    }

    public Double getUtilizationPercentage() {
        return utilizationPercentage;
    }

    public void setUtilizationPercentage(Double utilizationPercentage) {
        this.utilizationPercentage = utilizationPercentage;
    }
}