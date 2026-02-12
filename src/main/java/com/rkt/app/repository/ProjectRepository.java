package com.rkt.app.repository;

import com.rkt.app.entity.CustomerEntity;
import com.rkt.app.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long> {
    @Query(value = """
                select p.project_name
                from projects p
                where p.id = ?1
            """, nativeQuery = true)
    String getProjectNameByProjectId(long projectId);

    boolean existsByCustomerEntity(CustomerEntity customerEntity);
}
