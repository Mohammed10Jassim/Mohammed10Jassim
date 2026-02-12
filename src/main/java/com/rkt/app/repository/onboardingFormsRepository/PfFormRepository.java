package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.PfFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PfFormRepository extends JpaRepository<PfFormEntity, Long> {

    boolean existsByUserEntity(UserEntity user);

    //List<PfFormEntity> findByUserEntity(UserEntity user);
}
