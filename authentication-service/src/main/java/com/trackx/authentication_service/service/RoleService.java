package com.trackx.authentication_service.service;

import com.trackx.authentication_service.entity.Role;

import java.util.Set;

public interface RoleService {
    Set<Role> fetchRoles(String username);
}
