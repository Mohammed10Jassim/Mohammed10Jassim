package com.rkt.EmployeeOnboardingModule.repository;

import com.rkt.EmployeeOnboardingModule.entity.PaymentGratuityFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentGratuityFormRepository extends JpaRepository<PaymentGratuityFormEntity,Long> {
}
