package com.rkt.app.repository;

import com.rkt.app.entity.MailConfigEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MailConfigRepository extends JpaRepository<MailConfigEntity,Long> {
    Optional<MailConfigEntity> findByUserMail(String userMail);
    boolean existsByUserMail(String userMail);

    Optional<MailConfigEntity> findByNameContains(String name);

    Optional<MailConfigEntity> findByNameIgnoreCase(String name);
}
