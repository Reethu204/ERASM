package com.erasm.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "allocations")
public class Allocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allocation_id")
    private Long allocationId;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(nullable = false)
    private Integer allocationPercentage;

    @Column(nullable = false)
    private LocalDate allocationStart;

    @Column(nullable = false)
    private LocalDate allocationEnd;

    @Column(nullable = true)
    private String allocationStatus;

    public Allocation() {
    }

    public Long getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(Long allocationId) {
        this.allocationId = allocationId;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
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