package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.EmployeeSkillRequest;
import com.erasm.dto.response.EmployeeSkillResponse;

public interface EmployeeSkillService {

    EmployeeSkillResponse addEmployeeSkill(EmployeeSkillRequest request);

    EmployeeSkillResponse updateEmployeeSkill(Long id, EmployeeSkillRequest request);

    void deleteEmployeeSkill(Long id);

    EmployeeSkillResponse getEmployeeSkill(Long id);

    List<EmployeeSkillResponse> getAllEmployeeSkills();

}