package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.erasm.dto.request.EmployeeRequest;
import com.erasm.dto.response.EmployeeResponse;
import com.erasm.entity.Employee;
import com.erasm.entity.Role;
import com.erasm.entity.User;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.RoleRepository;
import com.erasm.repository.UserRepository;
import com.erasm.security.JwtService;
import com.erasm.service.AuditLogService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    AuthenticationManager authenticationManager;

    @Mock
    JwtService jwtService;

    @Mock
    UserRepository userRepository;

    @Mock
    EmployeeRepository employeeRepository;

    @Mock
    RoleRepository roleRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @Mock
    AuditLogService auditLogService;

    @InjectMocks
    AuthServiceImpl authService;

    @Test
    void register_ShouldCreateNewUser() {

        EmployeeRequest request = new EmployeeRequest();

        request.setFullName("John");
        request.setEmail("john@gmail.com");
        request.setPassword("password123");
        request.setEmployeeCode("EMP001");
        request.setDepartment("IT");
        request.setDesignation("Developer");
        request.setExperience(3.0);
        request.setStatus("ACTIVE");
        request.setRoleId(1L);

        Role role = new Role();
        role.setRoleId(1L);
        role.setRoleName("ADMIN");

        when(userRepository.existsByEmail(request.getEmail()))
                .thenReturn(false);

        when(roleRepository.findById(1L))
                .thenReturn(Optional.of(role));

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encodedPassword");

        EmployeeResponse response = authService.register(request);

        assertNotNull(response);

        verify(userRepository).save(any(User.class));
        verify(employeeRepository).save(any(Employee.class));
        verify(auditLogService).saveLog(anyString(), anyString());
    }

}