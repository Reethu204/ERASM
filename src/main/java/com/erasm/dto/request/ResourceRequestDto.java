package com.erasm.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ResourceRequestDto {


    @NotNull(message = "Project id is required")
    private Long projectId;


    @NotBlank(message = "Required skill is required")
    private String requiredSkill;


    @NotNull(message = "Required count is required")
    @Min(value = 1, message = "Required count must be at least 1")
    private Integer requiredCount;


    @NotNull(message = "Minimum experience is required")
    @Min(value = 0, message = "Experience cannot be negative")
    private Integer minimumExperience;


    @NotBlank(message = "Request status is required")
    private String requestStatus;



    public ResourceRequestDto() {
    }



    public ResourceRequestDto(Long projectId,
                              String requiredSkill,
                              Integer requiredCount,
                              Integer minimumExperience,
                              String requestStatus) {

        this.projectId = projectId;
        this.requiredSkill = requiredSkill;
        this.requiredCount = requiredCount;
        this.minimumExperience = minimumExperience;
        this.requestStatus = requestStatus;
    }



    public Long getProjectId() {
        return projectId;
    }


    public void setProjectId(Long projectId) {
        this.projectId = projectId;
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