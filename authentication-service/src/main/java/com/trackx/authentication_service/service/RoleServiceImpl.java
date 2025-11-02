package com.trackx.authentication_service.service;

import com.trackx.authentication_service.entity.Role;
import com.trackx.authentication_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RoleServiceImpl implements RoleService{

    @Autowired
    UserRepository userRepository;

    @Override
    public Set<Role> fetchRoles(String username) {
        return userRepository.findRolesByUsername(username);
    }
}
