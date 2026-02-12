package com.rkt.app.repository;

import com.rkt.app.entity.MailTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MailTemplateRepository extends JpaRepository<MailTemplateEntity, Long> {

    boolean existsByNameIgnoreCase(String name);

    MailTemplateEntity findByNameIgnoreCase(String name);

    Optional<MailTemplateEntity> findByCode(long code);
}
