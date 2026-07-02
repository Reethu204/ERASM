package com.erasm.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProjectRequest {


    @NotBlank(message = "Project name is required")
    private String projectName;


    @NotBlank(message = "Client name is required")
    private String clientName;


    @NotBlank(message = "Technology stack is required")
    private String technologyStack;


    @NotNull(message = "Budget is required")
    private BigDecimal budget;


    @NotNull(message = "Start date is required")
    private LocalDate startDate;


    @NotNull(message = "End date is required")
    private LocalDate endDate;


    @NotBlank(message = "Status is required")
    private String status;



    public ProjectRequest() {
    }



    public ProjectRequest(String projectName,
                          String clientName,
                          String technologyStack,
                          BigDecimal budget,
                          LocalDate startDate,
                          LocalDate endDate,
                          String status) {

        this.projectName = projectName;
        this.clientName = clientName;
        this.technologyStack = technologyStack;
        this.budget = budget;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }



    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }


    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }


    public String getTechnologyStack() {
        return technologyStack;
    }

    public void setTechnologyStack(String technologyStack) {
        this.technologyStack = technologyStack;
    }


    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }


    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }


    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}