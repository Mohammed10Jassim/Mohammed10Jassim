package com.rkt.app.dto.onboardingForms;

import com.rkt.app.enums.OnboardingFormKey;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class OnboardingFormStatusDto {

    private OnboardingFormKey formKey;
    private boolean completed;
    private LocalDateTime completedAt;
}