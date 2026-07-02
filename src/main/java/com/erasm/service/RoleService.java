package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.RoleRequest;
import com.erasm.dto.response.RoleResponse;

public interface RoleService {

    RoleResponse addRole(RoleRequest request);

    RoleResponse updateRole(Long roleId, RoleRequest request);

    void deleteRole(Long roleId);

    RoleResponse getRoleById(Long roleId);

    List<RoleResponse> getAllRoles();
}