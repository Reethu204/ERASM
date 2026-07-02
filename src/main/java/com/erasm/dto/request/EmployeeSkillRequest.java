package com.erasm.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeSkillRequest {


    @NotNull(message = "Employee id is required")
    private Long employeeId;


    @NotNull(message = "Skill id is required")
    private Long skillId;


    @NotBlank(message = "Skill level is required")
    private String skillLevel;


    @NotNull(message = "Experience years is required")
    private Double experienceYears;



    public EmployeeSkillRequest() {
    }



    public Long getEmployeeId() {
        return employeeId;
    }


    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }



    public Long getSkillId() {
        return skillId;
    }


    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }



    public String getSkillLevel() {
        return skillLevel;
    }


    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
    }



    public Double getExperienceYears() {
        return experienceYears;
    }


    public void setExperienceYears(Double experienceYears) {
        this.experienceYears = experienceYears;
    }

}