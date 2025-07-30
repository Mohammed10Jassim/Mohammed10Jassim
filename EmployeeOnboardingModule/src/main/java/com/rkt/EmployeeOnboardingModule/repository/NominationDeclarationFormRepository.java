package com.rkt.EmployeeOnboardingModule.repository;

import com.rkt.EmployeeOnboardingModule.entity.NominationDeclarationFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NominationDeclarationFormRepository extends JpaRepository<NominationDeclarationFormEntity,Long> {
}
