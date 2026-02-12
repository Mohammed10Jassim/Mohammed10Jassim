package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.convertor.onboardingFormsConverter.RevisedFormMapper;
import com.rkt.app.dto.onboardingForms.RevisedFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.RevisedFormEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.repository.onboardingFormsRepository.RevisedFormRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.RevisedFormService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RevisedFormServiceImpl implements RevisedFormService {
    private final UserOnboardingStatusService userOnboardingStatusService;

    private final RevisedFormRepository revisedFormRepository;

    private final UserService userService;

    @Transactional
    @Override
    public RevisedFormDto saveRevisedForm(RevisedFormDto dto) {

        UserEntity user = userService.getUserByToken();

        if(revisedFormRepository.existsByUserEntity(user))
        {
            throw new GeneralException("Revised Form already submitted for this user");
        }

        RevisedFormEntity entity = RevisedFormMapper.toEntity(dto, user);

        RevisedFormEntity saved = revisedFormRepository.save(entity);

        userOnboardingStatusService.markCompleted(
                user.getId(),
                OnboardingFormKey.REVISED
        );

        return RevisedFormMapper.toDto(saved);
    }

    @Override
    public RevisedFormDto getRevisedFormById(Long id) {

        UserEntity user = userService.getUserByToken();
        RevisedFormEntity entity = revisedFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("Revised Form Not Found"));

        if(!entity.getUserEntity().getId().equals(user.getId())) throw new GeneralException("Access denied");

        return RevisedFormMapper.toDto(entity);
    }

    @Override
    public List<RevisedFormDto> getAllRevisedForms() {
        return revisedFormRepository.findAll().stream()
                .map(RevisedFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public RevisedFormDto updateRevisedForm(Long id, RevisedFormDto dto) {

        UserEntity user = userService.getUserByToken();

        RevisedFormEntity existing = revisedFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("Revised Form not found"));

        if(!existing.getUserEntity().getId().equals(user.getId())) throw new GeneralException("Access denied");

        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getFatherHusbandName() != null) existing.setFatherHusbandName(dto.getFatherHusbandName());
        if (dto.getDateOfBirth() != null) existing.setDateOfBirth(dto.getDateOfBirth());
        if (dto.getSex() != null) existing.setSex(dto.getSex());
        if (dto.getMartialStatus() != null) existing.setMartialStatus(dto.getMartialStatus());
        if (dto.getAccountNumber() != null) existing.setAccountNumber(dto.getAccountNumber());
        if (dto.getPermanentAddress() != null) existing.setPermanentAddress(dto.getPermanentAddress());
        if (dto.getTemporaryAddress() != null) existing.setTemporaryAddress(dto.getTemporaryAddress());
        if (dto.getNomineeName() != null) existing.setNomineeName(dto.getNomineeName());
        if (dto.getNomineeAddress() != null) existing.setNomineeAddress(dto.getNomineeAddress());
        if (dto.getNomineeRelation() != null) existing.setNomineeRelation(dto.getNomineeRelation());
        if (dto.getNomineeDateOfBirth() != null) existing.setNomineeDateOfBirth(dto.getNomineeDateOfBirth());
        if (dto.getNomineeShare() != null) existing.setNomineeShare(dto.getNomineeShare());
        existing.setNomineeMinor(dto.isNomineeMinor());
        if (dto.getNomineeGuardianNameRelationAddress() != null) existing.setNomineeGuardianNameRelationAddress(dto.getNomineeGuardianNameRelationAddress());
        if (dto.getFamilyMember1() != null) existing.setFamilyMember1(dto.getFamilyMember1());
        if (dto.getFamilyMember2() != null) existing.setFamilyMember2(dto.getFamilyMember2());
        if (dto.getFamilyMember3() != null) existing.setFamilyMember3(dto.getFamilyMember3());
        if (dto.getFamilyMember4() != null) existing.setFamilyMember4(dto.getFamilyMember4());
        if (dto.getAddrress1() != null) existing.setAddrress1(dto.getAddrress1());
        if (dto.getAddrress2() != null) existing.setAddrress2(dto.getAddrress2());
        if (dto.getAddrress3() != null) existing.setAddrress3(dto.getAddrress3());
        if (dto.getAddrress4() != null) existing.setAddrress4(dto.getAddrress4());
        if (dto.getDateOfBirth1() != null) existing.setDateOfBirth1(dto.getDateOfBirth1());
        if (dto.getDateOfBirth2() != null) existing.setDateOfBirth2(dto.getDateOfBirth2());
        if (dto.getDateOfBirth3() != null) existing.setDateOfBirth3(dto.getDateOfBirth3());
        if (dto.getDateOfBirth4() != null) existing.setDateOfBirth4(dto.getDateOfBirth4());
        if (dto.getRelation1() != null) existing.setRelation1(dto.getRelation1());
        if (dto.getRelation2() != null) existing.setRelation2(dto.getRelation2());
        if (dto.getRelation3() != null) existing.setRelation3(dto.getRelation3());
        if (dto.getRelation4() != null) existing.setRelation4(dto.getRelation4());
        if (dto.getWidowPensionNomineeNameAndAddress1() != null) existing.setWidowPensionNomineeNameAndAddress1(dto.getWidowPensionNomineeNameAndAddress1());
        if (dto.getWidowPensionNomineeNameAndAddress2() != null) existing.setWidowPensionNomineeNameAndAddress2(dto.getWidowPensionNomineeNameAndAddress2());
        if (dto.getWidowPensionNomineeNameAndAddress3() != null) existing.setWidowPensionNomineeNameAndAddress3(dto.getWidowPensionNomineeNameAndAddress3());
        if (dto.getWidowPensionNomineeNameAndAddress4() != null) existing.setWidowPensionNomineeNameAndAddress4(dto.getWidowPensionNomineeNameAndAddress4());
        if (dto.getWidowPensionNomineeDateOfBirth1() != null) existing.setWidowPensionNomineeDateOfBirth1(dto.getWidowPensionNomineeDateOfBirth1());
        if (dto.getWidowPensionNomineeDateOfBirth2() != null) existing.setWidowPensionNomineeDateOfBirth2(dto.getWidowPensionNomineeDateOfBirth2());
        if (dto.getWidowPensionNomineeDateOfBirth3() != null) existing.setWidowPensionNomineeDateOfBirth3(dto.getWidowPensionNomineeDateOfBirth3());
        if (dto.getWidowPensionNomineeDateOfBirth4() != null) existing.setWidowPensionNomineeDateOfBirth4(dto.getWidowPensionNomineeDateOfBirth4());
        if (dto.getWidowPensionNomineeRelation1() != null) existing.setWidowPensionNomineeRelation1(dto.getWidowPensionNomineeRelation1());
        if (dto.getWidowPensionNomineeRelation2() != null) existing.setWidowPensionNomineeRelation2(dto.getWidowPensionNomineeRelation2());
        if (dto.getWidowPensionNomineeRelation3() != null) existing.setWidowPensionNomineeRelation3(dto.getWidowPensionNomineeRelation3());
        if (dto.getWidowPensionNomineeRelation4() != null) existing.setWidowPensionNomineeRelation4(dto.getWidowPensionNomineeRelation4());
        RevisedFormEntity updated = revisedFormRepository.save(existing);

        userOnboardingStatusService.markCompleted(
                existing.getUserEntity().getId(),
                OnboardingFormKey.REVISED
        );

        return RevisedFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteRevisedFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        RevisedFormEntity entity = revisedFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("Revised Form not found"));
        if(!entity.getUserEntity().getId().equals(user.getId()))
        {
            throw new GeneralException("Access denied");
        }
        entity.setUserEntity(null);

        revisedFormRepository.deleteById(id);

        System.out.println("Revised form data deleted successfully....");
    }
}

