package com.rkt.app.repository;

import com.rkt.app.entity.DepartmentTaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface DepartmentTaskRepository extends JpaRepository<DepartmentTaskEntity, Long> {

    List<DepartmentTaskEntity> findByDepartmentEntity_CodeAndStatus(long departmentCode, boolean status);
}
