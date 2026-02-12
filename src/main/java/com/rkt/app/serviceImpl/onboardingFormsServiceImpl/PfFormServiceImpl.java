package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.convertor.onboardingFormsConverter.PfFormMapper;
import com.rkt.app.dto.onboardingForms.PfFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.PfFormEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.exception.GeneralException;

import com.rkt.app.repository.onboardingFormsRepository.PfFormRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.PfFormService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PfFormServiceImpl implements PfFormService {

    private final PfFormRepository pfFormRepository;
    private final UserService userService;
    private final UserOnboardingStatusService userOnboardingStatusService;

    @Override
    @Transactional
    public PfFormDto savePfForm(PfFormDto dto) {

        UserEntity user = userService.getUserByToken();

        if (pfFormRepository.existsByUserEntity(user)) {
            throw new GeneralException("PF Form already submitted for this user");
        }

        handlePassportDetails(dto);

        PfFormEntity entity = PfFormMapper.toEntity(dto, user);
        PfFormEntity saved = pfFormRepository.save(entity);

        userOnboardingStatusService.markCompleted(
                user.getId(),
                OnboardingFormKey.PF
        );

        return PfFormMapper.toDto(saved);
    }


    @Override
    public PfFormDto getPfFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        PfFormEntity entity = pfFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("PF Form not found"));

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        return PfFormMapper.toDto(entity);
    }

    @Override
    public List<PfFormDto> getAllPfForms() {

        return pfFormRepository.findAll()
                .stream()
                .map(PfFormMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional
    public PfFormDto updatePfForm(Long id, PfFormDto dto) {

        UserEntity user = userService.getUserByToken();

        PfFormEntity entity = pfFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("PF Form not found"));

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        handlePassportDetails(dto);

        entity.setName(dto.getName());
        entity.setDob(dto.getDob());
        entity.setFhName(dto.getFhName());
        entity.setRelationship(dto.getRelationship());
        entity.setGender(dto.getGender());
        entity.setMobile(dto.getMobile());
        entity.setEmail(dto.getEmail());
        entity.setEarlierPfMember(dto.isEarlierPfMember());
        entity.setEarlierPensionMember(dto.isEarlierPensionMember());
        entity.setUan(dto.getUan());
        entity.setDateOfExit(dto.getDateOfExit());
        entity.setSchemeCertificateNumber(dto.getSchemeCertificateNumber());
        entity.setPpoNumber(dto.getPpoNumber());
        entity.setInternationalWorker(dto.isInternationalWorker());
        entity.setCountryOfOrigin(dto.getCountryOfOrigin());
        entity.setPassportNumber(dto.getPassportNumber());
        entity.setPassportValidFrom(dto.getPassportValidFrom());
        entity.setPassportValidTo(dto.getPassportValidTo());
        entity.setEducationalQualification(dto.getEducationalQualification());
        entity.setMaritalStatus(dto.getMaritalStatus());
        entity.setSpeciallyAble(dto.isSpeciallyAble());
        entity.setSpeciallyAbleCategory(dto.getSpeciallyAbleCategory());
        entity.setBankName(dto.getBankName());
        entity.setBankNumber(dto.getBankNumber());
        entity.setBankRemarks(dto.getBankRemarks());
        entity.setAadharName(dto.getAadharName());
        entity.setAadharNumber(dto.getAadharNumber());
        entity.setAadharRemarks(dto.getAadharRemarks());
        entity.setPanName(dto.getPanName());
        entity.setPanNumber(dto.getPanNumber());
        entity.setPanRemarks(dto.getPanRemarks());
        entity.setPassportName(dto.getPassportName());
        entity.setPassportRemarks(dto.getPassportRemarks());
        entity.setDrivingLicenceName(dto.getDrivingLicenceName());
        entity.setDrivingLicenceNumber(dto.getDrivingLicenceNumber());
        entity.setDrivingLicenceRemarks(dto.getDrivingLicenceRemarks());
        entity.setEsicCardName(dto.getEsicCardName());
        entity.setEsicCardNumber(dto.getEsicCardNumber());
        entity.setEsicCardRemarks(dto.getEsicCardRemarks());

        PfFormEntity updated = pfFormRepository.save(entity);

        return PfFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deletePfFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        PfFormEntity entity = pfFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("PF Form not found"));

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        entity.setUserEntity(null);

        pfFormRepository.delete(entity);

        System.out.println("PF form deleted successfully....");
    }

    private void handlePassportDetails(PfFormDto dto) {

        if (dto.isInternationalWorker()) {

            if (dto.getPassportNumber() == null || dto.getPassportNumber().isBlank()
                    || dto.getPassportValidFrom() == null
                    || dto.getPassportValidTo() == null
                    || dto.getCountryOfOrigin() == null || dto.getCountryOfOrigin().isBlank()) {

                throw new GeneralException(
                        "Passport details are mandatory when International Worker is true"
                );
            }

        } else {

            dto.setPassportNumber(null);
            dto.setPassportValidFrom(null);
            dto.setPassportValidTo(null);
            dto.setPassportName(null);
            dto.setPassportRemarks(null);
            dto.setCountryOfOrigin(null);
        }
    }

}


