package com.rkt.app.repository;

import com.rkt.app.entity.OtpEntity;
import com.rkt.app.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpEntity, Long> {
    Optional<OtpEntity> findByUserEntity(UserEntity userEntity);
}
