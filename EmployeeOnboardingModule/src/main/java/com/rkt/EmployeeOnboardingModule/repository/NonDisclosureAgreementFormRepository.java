package com.rkt.EmployeeOnboardingModule.repository;

import com.rkt.EmployeeOnboardingModule.entity.NonDisclosureAgreementFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NonDisclosureAgreementFormRepository extends JpaRepository<NonDisclosureAgreementFormEntity,Long> {
}
