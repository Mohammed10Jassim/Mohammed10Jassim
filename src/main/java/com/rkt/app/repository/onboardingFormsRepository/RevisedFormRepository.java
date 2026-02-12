package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.RevisedFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevisedFormRepository extends JpaRepository<RevisedFormEntity,Long> {

    boolean existsByUserEntity(UserEntity userEntity);
}
