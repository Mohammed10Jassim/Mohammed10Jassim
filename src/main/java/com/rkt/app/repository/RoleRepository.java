package com.rkt.app.repository;

import com.rkt.app.entity.RolesEntity;
import com.rkt.app.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RolesEntity,Long> {
    long deleteByRoleId(long roleId);
    Optional<RolesEntity> findByRoleId(long roleId);

    RolesEntity findBySetOfUsers(UserEntity setOfUsers);
    Optional<RolesEntity> findByRoleIgnoreCase(String role);
    RolesEntity findByRole(String role);
    boolean existsByRole(String role);
}
