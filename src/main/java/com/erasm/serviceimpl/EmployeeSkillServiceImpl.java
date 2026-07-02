package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.erasm.dto.request.EmployeeSkillRequest;
import com.erasm.dto.response.EmployeeSkillResponse;
import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeSkill;
import com.erasm.entity.Skill;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.EmployeeSkillRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.EmployeeSkillService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmployeeSkillServiceImpl implements EmployeeSkillService {

    private final EmployeeSkillRepository employeeSkillRepository;
    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;
    private final AuditLogService auditLogService;
    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeSkillServiceImpl.class);

    public EmployeeSkillServiceImpl(
            EmployeeSkillRepository employeeSkillRepository,
            EmployeeRepository employeeRepository,
            SkillRepository skillRepository,
            AuditLogService auditLogService) {

        this.employeeSkillRepository = employeeSkillRepository;
        this.employeeRepository = employeeRepository;
        this.skillRepository = skillRepository;
        this.auditLogService = auditLogService;
    }

    @Override
    public EmployeeSkillResponse addEmployeeSkill(EmployeeSkillRequest request) {
    	logger.info("Adding skill for employee ID: {}", request.getEmployeeId());
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found."));

        Skill skill = skillRepository.findById(request.getSkillId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Skill not found."));

        EmployeeSkill employeeSkill = new EmployeeSkill();

        employeeSkill.setEmployee(employee);
        employeeSkill.setSkill(skill);
        employeeSkill.setSkillLevel(request.getSkillLevel());
        employeeSkill.setExperienceYears(request.getExperienceYears());

        employeeSkill = employeeSkillRepository.save(employeeSkill);
        auditLogService.saveLog(
                "Employee Skill Added",
                employee.getUser().getEmail());

        EmployeeSkillResponse response = new EmployeeSkillResponse();

        response.setEmployeeSkillId(employeeSkill.getEmployeeSkillId());
        response.setEmployeeName(employee.getUser().getFullName());
        response.setSkillName(skill.getSkillName());
        response.setSkillLevel(employeeSkill.getSkillLevel());
        response.setExperienceYears(employeeSkill.getExperienceYears());
        logger.info("Employee skill added successfully.");
        return response;
    }

    @Override
    public EmployeeSkillResponse updateEmployeeSkill(Long id, EmployeeSkillRequest request) {
    	logger.info("Updating employee skill ID: {}", id);
        EmployeeSkill employeeSkill = employeeSkillRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee Skill not found."));

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found."));

        Skill skill = skillRepository.findById(request.getSkillId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Skill not found."));

        employeeSkill.setEmployee(employee);
        employeeSkill.setSkill(skill);
        employeeSkill.setSkillLevel(request.getSkillLevel());
        employeeSkill.setExperienceYears(request.getExperienceYears());

        employeeSkill = employeeSkillRepository.save(employeeSkill);
        auditLogService.saveLog(
                "Employee Skill Updated",
                employee.getUser().getEmail());

        EmployeeSkillResponse response = new EmployeeSkillResponse();

        response.setEmployeeSkillId(employeeSkill.getEmployeeSkillId());
        response.setEmployeeName(employee.getUser().getFullName());
        response.setSkillName(skill.getSkillName());
        response.setSkillLevel(employeeSkill.getSkillLevel());
        response.setExperienceYears(employeeSkill.getExperienceYears());
        logger.info("Employee skill updated successfully.");
        return response;
    }

    @Override
    public void deleteEmployeeSkill(Long id) {
    	logger.info("Deleting employee skill ID: {}", id);
        EmployeeSkill employeeSkill = employeeSkillRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee Skill not found."));
        auditLogService.saveLog(
                "Employee Skill Deleted",
                employeeSkill.getEmployee().getUser().getEmail());
        employeeSkillRepository.delete(employeeSkill);
        logger.info("Employee skill deleted successfully.");
    }

    @Override
    public EmployeeSkillResponse getEmployeeSkill(Long id) {
    	logger.info("Fetching employee skill ID: {}", id);
        EmployeeSkill employeeSkill = employeeSkillRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee Skill not found."));

        EmployeeSkillResponse response = new EmployeeSkillResponse();

        response.setEmployeeSkillId(employeeSkill.getEmployeeSkillId());
        response.setEmployeeName(employeeSkill.getEmployee().getUser().getFullName());
        response.setSkillName(employeeSkill.getSkill().getSkillName());
        response.setSkillLevel(employeeSkill.getSkillLevel());
        response.setExperienceYears(employeeSkill.getExperienceYears());
        logger.info("Employee skill fetched successfully.");
        return response;
    }

    @Override
    public List<EmployeeSkillResponse> getAllEmployeeSkills() {
    	logger.info("Fetching all employee skills.");
        return employeeSkillRepository.findAll()
                .stream()
                .map(employeeSkill -> {

                    EmployeeSkillResponse response = new EmployeeSkillResponse();

                    response.setEmployeeSkillId(employeeSkill.getEmployeeSkillId());
                    response.setEmployeeName(employeeSkill.getEmployee().getUser().getFullName());
                    response.setSkillName(employeeSkill.getSkill().getSkillName());
                    response.setSkillLevel(employeeSkill.getSkillLevel());
                    response.setExperienceYears(employeeSkill.getExperienceYears());
                    logger.info("Employee skills fetched successfully.");
                    return response;

                }).collect(Collectors.toList());
    }
}