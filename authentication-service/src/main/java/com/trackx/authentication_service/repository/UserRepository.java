package com.trackx.authentication_service.repository;

import com.trackx.authentication_service.entity.Role;
import com.trackx.authentication_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    User findByUsername(String username);

    @Query("SELECT u.roles FROM User u WHERE u.username = :username")
    Set<Role> findRolesByUsername(String username);

    @Query("from User where username=:username")
    User fetchUserbyUsername(String username);
}
