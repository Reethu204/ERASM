package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.erasm.dto.request.RoleRequest;
import com.erasm.dto.response.RoleResponse;
import com.erasm.entity.Role;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.RoleRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoleServiceImplTest {

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private RoleServiceImpl roleService;

    @Test
    void addRole_ShouldAddRoleSuccessfully() {

        RoleRequest request = new RoleRequest();
        request.setRoleName("ADMIN");
        request.setDescription("Administrator");

        when(roleRepository.existsByRoleName("ADMIN"))
                .thenReturn(false);

        RoleResponse response = roleService.addRole(request);

        assertNotNull(response);

        verify(roleRepository).save(any(Role.class));
    }

    @Test
    void getRoleById_ShouldReturnRole() {

        Role role = new Role();
        role.setRoleId(1L);
        role.setRoleName("ADMIN");
        role.setDescription("Administrator");

        when(roleRepository.findById(1L))
                .thenReturn(Optional.of(role));

        RoleResponse response = roleService.getRoleById(1L);

        assertEquals("ADMIN", response.getRoleName());
    }

    @Test
    void getAllRoles_ShouldReturnList() {

        Role role = new Role();
        role.setRoleName("ADMIN");

        when(roleRepository.findAll())
                .thenReturn(List.of(role));

        List<RoleResponse> list = roleService.getAllRoles();

        assertEquals(1, list.size());
    }

    @Test
    void deleteRole_ShouldDeleteRole() {

        Role role = new Role();

        when(roleRepository.findById(1L))
                .thenReturn(Optional.of(role));

        roleService.deleteRole(1L);

        verify(roleRepository).delete(role);
    }

    @Test
    void addRole_ShouldThrowDuplicateException() {

        RoleRequest request = new RoleRequest();
        request.setRoleName("ADMIN");

        when(roleRepository.existsByRoleName("ADMIN"))
                .thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> roleService.addRole(request)
        );
    }

    @Test
    void getRole_ShouldThrowNotFoundException() {

        when(roleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> roleService.getRoleById(1L)
        );
    }

}