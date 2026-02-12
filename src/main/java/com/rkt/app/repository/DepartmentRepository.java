package com.rkt.app.repository;

import com.rkt.app.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity , Long> {

    Optional<DepartmentEntity> findByManager_Id(Long id);

    boolean existsByManager_Id(Long id);

    Optional<DepartmentEntity> findByCode(long code);

    boolean existsByDepartmentName(String departmentName);

    Optional<DepartmentEntity> findByDepartmentNameIgnoreCase(String departmentName);
}
