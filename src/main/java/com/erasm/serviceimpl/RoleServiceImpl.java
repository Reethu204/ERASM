package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.erasm.dto.request.RoleRequest;
import com.erasm.dto.response.RoleResponse;
import com.erasm.entity.Role;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.RoleRepository;
import com.erasm.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private static final Logger logger =
            LoggerFactory.getLogger(RoleServiceImpl.class);

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }
    @Override
    public RoleResponse addRole(RoleRequest request) {
    	logger.info("Adding role: {}", request.getRoleName());
    	logger.warn("Role already exists: {}", request.getRoleName());
        if (roleRepository.existsByRoleName(request.getRoleName())) {
            throw new DuplicateResourceException("Role already exists.");
        }

        Role role = new Role();

        role.setRoleName(request.getRoleName());
        role.setDescription(request.getDescription());

        role = roleRepository.save(role);

        RoleResponse response = new RoleResponse();

        response.setRoleId(role.getRoleId());
        response.setRoleName(role.getRoleName());
        response.setDescription(role.getDescription());
        logger.info("Role added successfully.");
        return response;
    }

    @Override
    public RoleResponse updateRole(Long roleId, RoleRequest request) {
    	logger.info("Updating role ID: {}", roleId);
    	logger.warn("Duplicate role name: {}", request.getRoleName());
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found."));

        if (!role.getRoleName().equals(request.getRoleName())
                && roleRepository.existsByRoleName(request.getRoleName())) {

            throw new DuplicateResourceException("Role already exists.");
        }

        role.setRoleName(request.getRoleName());
        role.setDescription(request.getDescription());

        role = roleRepository.save(role);

        RoleResponse response = new RoleResponse();

        response.setRoleId(role.getRoleId());
        response.setRoleName(role.getRoleName());
        response.setDescription(role.getDescription());
        logger.info("Role updated successfully.");
        return response;
    }
    @Override
    public void deleteRole(Long roleId) {
    	logger.info("Deleting role ID: {}", roleId);
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found."));
        logger.info("Role deleted successfully.");
        roleRepository.delete(role);
    }

    @Override
    public RoleResponse getRoleById(Long roleId) {
    	logger.info("Fetching role ID: {}", roleId);
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found."));

        RoleResponse response = new RoleResponse();

        response.setRoleId(role.getRoleId());
        response.setRoleName(role.getRoleName());
        response.setDescription(role.getDescription());
        logger.info("Role fetched successfully.");
        return response;
    }
    @Override
    public List<RoleResponse> getAllRoles() {
    	logger.info("Fetching all roles.");
        return roleRepository.findAll()
                .stream()
                .map(role -> {

                    RoleResponse response = new RoleResponse();

                    response.setRoleId(role.getRoleId());
                    response.setRoleName(role.getRoleName());
                    response.setDescription(role.getDescription());
                    logger.info("Roles fetched successfully.");
                    return response;

                })
                .collect(Collectors.toList());
    }
}