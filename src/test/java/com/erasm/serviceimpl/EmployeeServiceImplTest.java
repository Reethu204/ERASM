package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.util.Arrays;
import java.util.List;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.erasm.dto.request.EmployeeRequest;
import com.erasm.dto.response.EmployeeResponse;
import com.erasm.entity.Employee;
import com.erasm.entity.Role;
import com.erasm.entity.User;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.RoleRepository;
import com.erasm.repository.UserRepository;
import com.erasm.service.AuditLogService;


@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void addEmployee_ShouldAddEmployeeSuccessfully() {

        EmployeeRequest request = new EmployeeRequest();
        request.setFullName("John");
        request.setEmail("john@gmail.com");
        request.setPassword("123456");
        request.setEmployeeCode("EMP001");
        request.setDepartment("IT");
        request.setDesignation("Developer");
        request.setStatus("ACTIVE");
        request.setRoleId(1L);

        

        Role role = new Role();
        role.setRoleId(1L);
        role.setRoleName("ADMIN");

        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(employeeRepository.existsByEmployeeCode(anyString())).thenReturn(false);
        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");

        EmployeeResponse response = employeeService.addEmployee(request);

        assertNotNull(response);

        verify(userRepository).save(any(User.class));
        verify(employeeRepository).save(any(Employee.class));
        verify(auditLogService).saveLog(anyString(), anyString());
    }
    @Test
    void getEmployeeById_ShouldReturnEmployee() {

        User user = new User();
        user.setFullName("John");
        user.setEmail("john@gmail.com");

        Role role = new Role();
        role.setRoleName("ADMIN");

        Employee employee = new Employee();
        employee.setEmployeeId(1L);
        employee.setEmployeeCode("EMP001");
        employee.setDepartment("IT");
        employee.setDesignation("Developer");
        employee.setStatus("ACTIVE");
        employee.setUser(user);
        employee.setRole(role);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        EmployeeResponse response =
                employeeService.getEmployeeById(1L);

        assertEquals("John", response.getFullName());

        verify(employeeRepository).findById(1L);
    }
    @Test
    void deleteEmployee_ShouldDeleteEmployee() {

        User user = new User();
        user.setEmail("john@gmail.com");

        Employee employee = new Employee();
        employee.setUser(user);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository).delete(employee);

        verify(userRepository).delete(user);

        verify(auditLogService)
                .saveLog(anyString(), anyString());
    }
    @Test
    void addEmployee_ShouldThrowDuplicateEmailException() {

        EmployeeRequest request = new EmployeeRequest();
        request.setEmail("john@gmail.com");

        when(userRepository.existsByEmail(anyString()))
                .thenReturn(true);

        assertThrows(
                RuntimeException.class,
                () -> employeeService.addEmployee(request)
        );
    }
    @Test
    void getAllEmployees_ShouldReturnList() {

        User user = new User();
        user.setFullName("John");
        user.setEmail("john@gmail.com");

        Role role = new Role();
        role.setRoleName("ADMIN");

        Employee employee = new Employee();
        employee.setUser(user);
        employee.setRole(role);

        when(employeeRepository.findAll())
        .thenReturn(Arrays.asList(employee));

        List<EmployeeResponse> list =
                employeeService.getAllEmployees();

        assertEquals(1, list.size());
    }
    
    
}