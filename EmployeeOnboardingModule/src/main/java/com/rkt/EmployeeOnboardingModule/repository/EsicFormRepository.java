package com.rkt.EmployeeOnboardingModule.repository;

import com.rkt.EmployeeOnboardingModule.entity.EsicFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EsicFormRepository extends JpaRepository<EsicFormEntity,Long> {

//    @Modifying
//    @Transactional
//    @Query(value = "DELETE FROM esic_form  WHERE id = :id", nativeQuery = true)
//    void deleteEsicFormById(@Param("id") Long id);
}
