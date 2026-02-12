package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.EsicFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EsicFormRepository extends JpaRepository<EsicFormEntity, Long> {

    boolean existsByUserEntity(UserEntity user);

    //List<EsicFormEntity> findByUserEntity(UserEntity user);
}

