package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.onboardingFormsEntity.UserOnboardingStatusEntity;
import com.rkt.app.enums.OnboardingFormKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserOnboardingStatusRepository extends JpaRepository<UserOnboardingStatusEntity, Long> {

    Optional<UserOnboardingStatusEntity> findByUserIdAndFormKey(
            Long userId,
            OnboardingFormKey formKey
    );

    List<UserOnboardingStatusEntity> findByUserId(Long userId);

    @Query(
            value = """
            SELECT *
            FROM user_onboarding_status
            WHERE user_entity_id = :userId
              AND is_completed = true
            """,
            nativeQuery = true
    )
    List<UserOnboardingStatusEntity> findCompletedFormsByUserId(
            @Param("userId") Long userId
    );

    @Query(
            value = """
        SELECT 
            u.id AS userId,
            u.name AS name,
            e.emp_id AS employeeCode,

            MAX(CASE WHEN s.form_key = 'ESIC' THEN 1 ELSE 0 END) AS ESIC,
            MAX(CASE WHEN s.form_key = 'JOINING' THEN 1 ELSE 0 END) AS JOINING,
            MAX(CASE WHEN s.form_key = 'NOMINATION_DECLARATION' THEN 1 ELSE 0 END) AS NOMINATION_DECLARATION,
            MAX(CASE WHEN s.form_key = 'NON_DISCLOSURE_AGREEMENT' THEN 1 ELSE 0 END) AS NON_DISCLOSURE_AGREEMENT,
            MAX(CASE WHEN s.form_key = 'PAYMENT_GRATUITY' THEN 1 ELSE 0 END) AS PAYMENT_GRATUITY,
            MAX(CASE WHEN s.form_key = 'PF' THEN 1 ELSE 0 END) AS PF,
            MAX(CASE WHEN s.form_key = 'REVISED' THEN 1 ELSE 0 END) AS REVISED

        FROM users u
        LEFT JOIN employee e ON e.user_id = u.id
        LEFT JOIN user_onboarding_status s 
               ON s.user_entity_id = u.id 
              AND s.is_completed = true

        GROUP BY u.id, u.name, e.emp_id
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM users
        """,
            nativeQuery = true
    )
    Page<Object[]> findAllUsersWithOnboardingStatus(Pageable pageable);






}
