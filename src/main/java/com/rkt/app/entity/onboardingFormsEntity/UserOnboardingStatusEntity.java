package com.rkt.app.entity.onboardingFormsEntity;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.enums.OnboardingFormKey;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_onboarding_status",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_entity_id", "form_key"})
        },
        indexes = {
                @Index(name = "idx_user_form", columnList = "user_entity_id, form_key")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserOnboardingStatusEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Existing UserEntity
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_entity_id", nullable = false)
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    @Column(name = "form_key", nullable = false, length = 50)
    private OnboardingFormKey formKey;

    @Column(name = "is_completed", nullable = false)
    private Boolean isCompleted = false;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;
}
