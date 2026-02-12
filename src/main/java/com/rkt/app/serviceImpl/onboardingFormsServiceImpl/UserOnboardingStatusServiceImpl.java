package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.dto.onboardingForms.OnboardingFormStatusDto;
import com.rkt.app.dto.responseDto.onboardingForm.AdminUserOnboardingFormStatusDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.UserOnboardingStatusEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.repository.onboardingFormsRepository.UserOnboardingStatusRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserOnboardingStatusServiceImpl implements UserOnboardingStatusService {

    private final UserOnboardingStatusRepository repository;
    private final UserRepository userRepository;
    private final UserService userService;

    @Override
    @Transactional
    public void markCompleted(Long userId, OnboardingFormKey formKey) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id : " + userId));

        UserOnboardingStatusEntity status =
                repository.findByUserIdAndFormKey(userId, formKey)
                        .orElse(UserOnboardingStatusEntity.builder()
                                .user(user)
                                .formKey(formKey)
                                .isCompleted(false)
                                .build());

        status.setIsCompleted(true);
        status.setCompletedAt(LocalDateTime.now());

        repository.save(status);
    }

    @Override
    @Transactional
    public void markIncomplete(Long userId, OnboardingFormKey formKey) {

        repository.findByUserIdAndFormKey(userId, formKey)
                .ifPresent(status -> {
                    status.setIsCompleted(false);
                    status.setCompletedAt(null);
                    repository.save(status);
                });
    }

    @Override
    public List<OnboardingFormStatusDto> getUserOnboardingStatus(Long userId) {

        Long finalUserId;

        if (userId != null) {
            // ADMIN FLOW
            finalUserId = userId;
        } else {
            // USER FLOW (token based)
            UserEntity loggedInUser = userService.getUserByToken();
            finalUserId = loggedInUser.getId();
        }

        List<UserOnboardingStatusEntity> statuses =
                repository.findByUserId(userId);

        Map<OnboardingFormKey, UserOnboardingStatusEntity> statusMap =
                statuses.stream()
                        .collect(Collectors.toMap(
                                UserOnboardingStatusEntity::getFormKey,
                                s -> s
                        ));

        List<OnboardingFormStatusDto> response = new ArrayList<>();

        for (OnboardingFormKey formKey : OnboardingFormKey.values()) {

            UserOnboardingStatusEntity status = statusMap.get(formKey);

            response.add(new OnboardingFormStatusDto(
                    formKey,
                    status != null && Boolean.TRUE.equals(status.getIsCompleted()),
                    status != null ? status.getCompletedAt() : null
            ));
        }

        return response;
    }

    @Override
    public Page<AdminUserOnboardingFormStatusDto> getAllUsersOnboardingStatus(
            Pageable pageable
    ) {
        Page<Object[]> page =
                repository.findAllUsersWithOnboardingStatus(pageable);

        return page.map(row -> new AdminUserOnboardingFormStatusDto(
                ((Number) row[0]).longValue(),
                (String) row[1],
                row[2] != null ? ((Number) row[2]).longValue() : null,

                ((Number) row[3]).intValue(),
                ((Number) row[4]).intValue(),
                ((Number) row[5]).intValue(),
                ((Number) row[6]).intValue(),
                ((Number) row[7]).intValue(),
                ((Number) row[8]).intValue(),
                ((Number) row[9]).intValue()
        ));
    }



}