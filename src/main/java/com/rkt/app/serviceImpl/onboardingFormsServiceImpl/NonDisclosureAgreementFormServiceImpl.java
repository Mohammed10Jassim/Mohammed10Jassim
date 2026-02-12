package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.convertor.onboardingFormsConverter.NonDisclosureAgreementFormMapper;
import com.rkt.app.dto.onboardingForms.NonDisclosureAgreementFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.NonDisclosureAgreementFormEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.onboardingFormsRepository.NonDisclosureAgreementFormRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.NonDisclosureAgreementFormService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NonDisclosureAgreementFormServiceImpl
        implements NonDisclosureAgreementFormService {

    private final NonDisclosureAgreementFormRepository ndaFormRepository;
    private final UserService userService;
    private final UserOnboardingStatusService userOnboardingStatusService;

    @Override
    @Transactional
    public NonDisclosureAgreementFormDto saveNonDisclosureAgreementForm(
            NonDisclosureAgreementFormDto dto
    ) {
        UserEntity user = userService.getUserByToken();

        // prevent duplicate NDA per user
        if (ndaFormRepository.existsByUserEntity(user)) {
            throw new GeneralException(
                    "Non-Disclosure Agreement already submitted for this user"
            );
        }

        NonDisclosureAgreementFormEntity entity =
                NonDisclosureAgreementFormMapper.toEntity(dto, user);

        NonDisclosureAgreementFormEntity saved =
                ndaFormRepository.save(entity);

        userOnboardingStatusService.markCompleted(
                user.getId(),
                OnboardingFormKey.NON_DISCLOSURE_AGREEMENT
        );

        return NonDisclosureAgreementFormMapper.toDto(saved);
    }

    @Override
    public NonDisclosureAgreementFormDto getNonDisclosureAgreementFormById(
            Long id
    ) {
        UserEntity user = userService.getUserByToken();

        NonDisclosureAgreementFormEntity entity =
                ndaFormRepository.findById(id)
                        .orElseThrow(() ->
                                new GeneralException("NDA Form not found")
                        );

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        return NonDisclosureAgreementFormMapper.toDto(entity);
    }


    @Override
    public List<NonDisclosureAgreementFormDto> getAllNonDisclosureAgreementForms() {

        return ndaFormRepository.findAll().stream()
                .map(NonDisclosureAgreementFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public NonDisclosureAgreementFormDto updateNonDisclosureAgreementForm(
            Long id,
            NonDisclosureAgreementFormDto dto
    ) {
        UserEntity user = userService.getUserByToken();

        NonDisclosureAgreementFormEntity entity =
                ndaFormRepository.findById(id)
                        .orElseThrow(() ->
                                new GeneralException("NDA Form not found")
                        );

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        if (dto.getAgreementDate() != null)
            entity.setAgreementDate(dto.getAgreementDate());
        if (dto.getCompanyName() != null)
            entity.setCompanyName(dto.getCompanyName());
        if (dto.getCompanyAddress() != null)
            entity.setCompanyAddress(dto.getCompanyAddress());
        if (dto.getEmployeeName() != null)
            entity.setEmployeeName(dto.getEmployeeName());
        if (dto.getSignedDate() != null)
            entity.setSignedDate(dto.getSignedDate());
        if (dto.getCompanySignature() != null)
            entity.setCompanySignature(dto.getCompanySignature());
        if (dto.getEmployeeSignature() != null)
            entity.setEmployeeSignature(dto.getEmployeeSignature());

        NonDisclosureAgreementFormEntity updated =
                ndaFormRepository.save(entity);

        return NonDisclosureAgreementFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteNonDisclosureAgreementFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        NonDisclosureAgreementFormEntity entity =
                ndaFormRepository.findById(id)
                        .orElseThrow(() ->
                                new GeneralException("NDA Form not found")
                        );

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        entity.setUserEntity(null);

        ndaFormRepository.delete(entity);

        System.out.println("NDA form deleted successfully....");
    }
}
