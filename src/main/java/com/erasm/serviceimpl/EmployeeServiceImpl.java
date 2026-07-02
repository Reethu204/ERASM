package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.erasm.dto.request.EmployeeRequest;
import com.erasm.dto.response.EmployeeResponse;
import com.erasm.entity.Employee;
import com.erasm.entity.Role;
import com.erasm.entity.User;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.RoleRepository;
import com.erasm.repository.UserRepository;
import com.erasm.service.EmployeeService;
import com.erasm.service.AuditLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;
    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeServiceImpl.class);

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               UserRepository userRepository,
                               RoleRepository roleRepository,
                               PasswordEncoder passwordEncoder,
                               AuditLogService auditLogService) {

        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditLogService = auditLogService;
    }

    @Override
    
    public EmployeeResponse addEmployee(EmployeeRequest request) {
    	logger.warn("Duplicate email found: {}", request.getEmail());
    	logger.warn("Duplicate email found: {}", request.getEmail());
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }
        logger.warn("Duplicate employee code: {}", request.getEmployeeCode());
        if (employeeRepository.existsByEmployeeCode(request.getEmployeeCode())) {
            throw new DuplicateResourceException("Employee code already exists.");
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found."));

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setActive(true);

        user = userRepository.save(user);

        Employee employee = new Employee();
        employee.setEmployeeCode(request.getEmployeeCode());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setExperience(request.getExperience());
        employee.setStatus(request.getStatus());
        employee.setUser(user);
        employee.setRole(role);

        employee = employeeRepository.save(employee);

      
        auditLogService.saveLog("Employee Added", user.getEmail());

        EmployeeResponse response = new EmployeeResponse();
        response.setEmployeeId(employee.getEmployeeId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setEmployeeCode(employee.getEmployeeCode());
        response.setDepartment(employee.getDepartment());
        response.setDesignation(employee.getDesignation());
        response.setExperience(employee.getExperience());
        response.setStatus(employee.getStatus());
        response.setRoleName(role.getRoleName());
        logger.info("Employee added successfully: {}", user.getEmail());
        return response;
    }

    @Override
    public EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest request) {
    	logger.info("Updating employee with ID: {}", employeeId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found."));

        User user = employee.getUser();

        if (!user.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        if (!employee.getEmployeeCode().equals(request.getEmployeeCode())
                && employeeRepository.existsByEmployeeCode(request.getEmployeeCode())) {
            throw new DuplicateResourceException("Employee code already exists.");
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found."));

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        userRepository.save(user);

        employee.setEmployeeCode(request.getEmployeeCode());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setExperience(request.getExperience());
        employee.setStatus(request.getStatus());
        employee.setRole(role);

        employeeRepository.save(employee);

      
        auditLogService.saveLog("Employee Updated", user.getEmail());

        EmployeeResponse response = new EmployeeResponse();
        response.setEmployeeId(employee.getEmployeeId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setEmployeeCode(employee.getEmployeeCode());
        response.setDepartment(employee.getDepartment());
        response.setDesignation(employee.getDesignation());
        response.setExperience(employee.getExperience());
        response.setStatus(employee.getStatus());
        response.setRoleName(role.getRoleName());
        logger.info("Employee updated successfully: {}", user.getEmail());
        return response;
    }

    @Override
    public void deleteEmployee(Long employeeId) {
    	logger.info("Deleting employee with ID: {}", employeeId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found."));

       
        auditLogService.saveLog("Employee Deleted", employee.getUser().getEmail());

        employeeRepository.delete(employee);
        logger.info("Employee deleted successfully.");
        userRepository.delete(employee.getUser());
    }

    @Override
    public EmployeeResponse getEmployeeById(Long employeeId) {
    	logger.info("Employee deleted successfully.");
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found."));

        EmployeeResponse response = new EmployeeResponse();
        response.setEmployeeId(employee.getEmployeeId());
        response.setFullName(employee.getUser().getFullName());
        response.setEmail(employee.getUser().getEmail());
        response.setEmployeeCode(employee.getEmployeeCode());
        response.setDepartment(employee.getDepartment());
        response.setDesignation(employee.getDesignation());
        response.setExperience(employee.getExperience());
        response.setStatus(employee.getStatus());
        response.setRoleName(employee.getRole().getRoleName());
        logger.info("Employee details fetched successfully.");
        return response;
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
    	logger.info("Fetching all employees.");
        return employeeRepository.findAll().stream().map(employee -> {

            EmployeeResponse response = new EmployeeResponse();
            response.setEmployeeId(employee.getEmployeeId());
            response.setFullName(employee.getUser().getFullName());
            response.setEmail(employee.getUser().getEmail());
            response.setEmployeeCode(employee.getEmployeeCode());
            response.setDepartment(employee.getDepartment());
            response.setDesignation(employee.getDesignation());
            response.setExperience(employee.getExperience());
            response.setStatus(employee.getStatus());
            response.setRoleName(employee.getRole().getRoleName());
            logger.info("Total employees found: {}",
                    employeeRepository.count());
            return response;

        }).collect(Collectors.toList());
    }
}
//Employee management completed