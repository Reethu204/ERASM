package com.erasm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resource_requests")
public class ResourceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private Long requestId;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(nullable = false)
    private String requiredSkill;

    @Column(nullable = false)
    private Integer requiredCount;

    @Column(nullable = false)
    private Integer minimumExperience;

    @Column(nullable = false)
    private String requestStatus;

    public ResourceRequest() {
    }

    public ResourceRequest(Long requestId,
                           Project project,
                           String requiredSkill,
                           Integer requiredCount,
                           Integer minimumExperience,
                           String requestStatus) {

        this.requestId = requestId;
        this.project = project;
        this.requiredSkill = requiredSkill;
        this.requiredCount = requiredCount;
        this.minimumExperience = minimumExperience;
        this.requestStatus = requestStatus;
    }

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getRequiredSkill() {
        return requiredSkill;
    }

    public void setRequiredSkill(String requiredSkill) {
        this.requiredSkill = requiredSkill;
    }

    public Integer getRequiredCount() {
        return requiredCount;
    }

    public void setRequiredCount(Integer requiredCount) {
        this.requiredCount = requiredCount;
    }

    public Integer getMinimumExperience() {
        return minimumExperience;
    }

    public void setMinimumExperience(Integer minimumExperience) {
        this.minimumExperience = minimumExperience;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }
}