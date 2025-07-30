package com.rkt.EmployeeOnboardingModule.repository;

import com.rkt.EmployeeOnboardingModule.entity.PfFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PfFormRepository extends JpaRepository<PfFormEntity,Long> {
}
