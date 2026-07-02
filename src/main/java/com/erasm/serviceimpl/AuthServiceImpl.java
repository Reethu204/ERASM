package com.erasm.serviceimpl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.erasm.dto.request.AuthRequest;
import com.erasm.dto.request.EmployeeRequest;
import com.erasm.dto.response.AuthResponse;
import com.erasm.dto.response.EmployeeResponse;
import com.erasm.entity.Employee;
import com.erasm.entity.Role;
import com.erasm.entity.User;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.RoleRepository;
import com.erasm.repository.UserRepository;
import com.erasm.security.JwtService;
import com.erasm.service.AuditLogService;
import com.erasm.service.AuthService;
import com.erasm.dto.request.ChangePasswordRequest;
import com.erasm.exception.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;
    private static final Logger logger =
            LoggerFactory.getLogger(AuthServiceImpl.class);

    public AuthServiceImpl(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserRepository userRepository,
            EmployeeRepository employeeRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            AuditLogService auditLogService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.employeeRepository = employeeRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditLogService = auditLogService;
    }

    @Override
    public AuthResponse login(AuthRequest request) {


        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );


        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();


        String token =
                jwtService.generateToken(userDetails.getUsername());


        User user =
                userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));


        AuthResponse response = new AuthResponse();

        response.setToken(token);
        response.setEmail(user.getEmail());
        response.setRole(
                user.getEmployee()
                .getRole()
                .getRoleName()
        );
        auditLogService.saveLog(
                "User Login",
                user.getEmail());

        logger.info("User logged in successfully: {}", user.getEmail());
        return response;
    }
    @Override
    public void logout() {

        logger.info("User logged out.");

        // JWT is stateless.
        // Client should delete the token.
    }
    @Override
    public void changePassword(ChangePasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));

        if (!passwordEncoder.matches(
                request.getOldPassword(),
                user.getPassword())) {

            throw new BadRequestException("Old password is incorrect.");
        }

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()));

        userRepository.save(user);

        auditLogService.saveLog(
                "Password Changed",
                user.getEmail());
        logger.info("Password changed successfully for user: {}", user.getEmail());
    }


    @Override
    public EmployeeResponse register(EmployeeRequest request) {


        if(userRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already exists");
        }


        Role role =
                roleRepository.findById(request.getRoleId())
                .orElseThrow(() ->
                new ResourceNotFoundException("Role not found"));


        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
        user.setActive(true);


        userRepository.save(user);
        auditLogService.saveLog(
                "User Registered",
                user.getEmail());
        logger.info("New user registered successfully: {}", user.getEmail());



        Employee employee = new Employee();

        employee.setEmployeeCode(request.getEmployeeCode());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setExperience(request.getExperience());
        employee.setStatus(request.getStatus());

        employee.setUser(user);
        employee.setRole(role);


        employeeRepository.save(employee);



        EmployeeResponse response =
                new EmployeeResponse();


        response.setEmployeeId(
                employee.getEmployeeId()
        );

        response.setFullName(
                user.getFullName()
        );

        response.setEmail(
                user.getEmail()
        );

        response.setEmployeeCode(
                employee.getEmployeeCode()
        );

        response.setDepartment(
                employee.getDepartment()
        );

        response.setDesignation(
                employee.getDesignation()
        );

        response.setExperience(
                employee.getExperience()
        );

        response.setStatus(
                employee.getStatus()
        );

        response.setRoleName(
                role.getRoleName()
        );
        


        return response;
        
    }

}
//Authentication completed