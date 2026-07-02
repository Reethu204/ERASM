package com.erasm.dto.request;

import jakarta.validation.constraints.NotBlank;

public class SkillRequest {


    @NotBlank(message = "Skill name is required")
    private String skillName;


    @NotBlank(message = "Skill category is required")
    private String skillCategory;


    @NotBlank(message = "Description is required")
    private String description;



    public SkillRequest() {
    }



    public SkillRequest(String skillName,
                        String skillCategory,
                        String description) {

        this.skillName = skillName;
        this.skillCategory = skillCategory;
        this.description = description;
    }



    public String getSkillName() {
        return skillName;
    }


    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }



    public String getSkillCategory() {
        return skillCategory;
    }


    public void setSkillCategory(String skillCategory) {
        this.skillCategory = skillCategory;
    }



    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }

}