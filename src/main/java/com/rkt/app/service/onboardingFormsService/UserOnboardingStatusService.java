package com.rkt.app.service.onboardingFormsService;

import com.rkt.app.dto.onboardingForms.OnboardingFormStatusDto;
import com.rkt.app.dto.responseDto.onboardingForm.AdminUserOnboardingFormStatusDto;
import com.rkt.app.enums.OnboardingFormKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserOnboardingStatusService {

    void markCompleted(Long userId, OnboardingFormKey formKey);

    void markIncomplete(Long userId, OnboardingFormKey formKey);

    List<OnboardingFormStatusDto> getUserOnboardingStatus(Long userId);

    Page<AdminUserOnboardingFormStatusDto> getAllUsersOnboardingStatus(Pageable pageable);



}
