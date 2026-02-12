package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.NominationDeclarationFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NominationDeclarationFormRepository
        extends JpaRepository<NominationDeclarationFormEntity, Long> {

    boolean existsByUserEntity(UserEntity user);

    //List<NominationDeclarationFormEntity> findByUserEntity(UserEntity user);
}
