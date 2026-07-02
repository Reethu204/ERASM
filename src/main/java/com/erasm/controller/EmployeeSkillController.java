package com.erasm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.request.EmployeeSkillRequest;
import com.erasm.dto.response.EmployeeSkillResponse;
import com.erasm.service.EmployeeSkillService;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/employee-skills")
public class EmployeeSkillController {

    private final EmployeeSkillService employeeSkillService;

    public EmployeeSkillController(EmployeeSkillService employeeSkillService) {
        this.employeeSkillService = employeeSkillService;
    }
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PostMapping
    public ResponseEntity<EmployeeSkillResponse> addEmployeeSkill(
           @Valid  @RequestBody EmployeeSkillRequest request) {

        return new ResponseEntity<>(
                employeeSkillService.addEmployeeSkill(request),
                HttpStatus.CREATED);
    }
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeSkillResponse> updateEmployeeSkill(
            @PathVariable Long id,
           @Valid  @RequestBody EmployeeSkillRequest request) {

        return ResponseEntity.ok(
                employeeSkillService.updateEmployeeSkill(id, request));
    }
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeSkill(
            @PathVariable Long id) {

        employeeSkillService.deleteEmployeeSkill(id);

        return ResponseEntity.ok("Employee Skill deleted successfully.");
    }
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeSkillResponse> getEmployeeSkill(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeSkillService.getEmployeeSkill(id));
    }
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping
    public ResponseEntity<List<EmployeeSkillResponse>> getAllEmployeeSkills() {

        return ResponseEntity.ok(
                employeeSkillService.getAllEmployeeSkills());
    }
}