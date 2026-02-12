package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.convertor.onboardingFormsConverter.NominationDeclarationFormMapper;
import com.rkt.app.dto.onboardingForms.NominationDeclarationFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.NominationDeclarationFormEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.repository.onboardingFormsRepository.NominationDeclarationFormRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.NominationDeclarationFormService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NominationDeclrationFormServiceImpl implements NominationDeclarationFormService {

    private final NominationDeclarationFormRepository nominationDeclarationFormRepository;

    private final UserService userService;

    private final UserOnboardingStatusService userOnboardingStatusService;

    @Override
    @Transactional
    public NominationDeclarationFormDto saveForm(NominationDeclarationFormDto dto) {
        UserEntity user = userService.getUserByToken();

        if (nominationDeclarationFormRepository.existsByUserEntity(user)) {
            throw new GeneralException(
                    "Declaration Form already submitted"
            );
        }

        NominationDeclarationFormEntity entity = NominationDeclarationFormMapper.toEntity(dto, user);

        NominationDeclarationFormEntity saved = nominationDeclarationFormRepository.save(entity);

        userOnboardingStatusService.markCompleted(
                user.getId(),
                OnboardingFormKey.NOMINATION_DECLARATION
        );

        return NominationDeclarationFormMapper.toDto(saved);
    }

    @Override
    public NominationDeclarationFormDto getFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        NominationDeclarationFormEntity entity =
                nominationDeclarationFormRepository.findById(id)
                        .orElseThrow(() ->
                                new GeneralException("Declaration Form not found")
                        );

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        return NominationDeclarationFormMapper.toDto(entity);
    }


    @Override
    public List<NominationDeclarationFormDto> getAllForms() {

        return nominationDeclarationFormRepository.findAll()
                .stream().map(NominationDeclarationFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public NominationDeclarationFormDto updateFormById(
            Long id,
            NominationDeclarationFormDto dto
    ) {
        UserEntity user = userService.getUserByToken();

        NominationDeclarationFormEntity entity =
                nominationDeclarationFormRepository.findById(id)
                        .orElseThrow(() ->
                                new GeneralException("Declaration Form not found")
                        );

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        if (dto.getEmployeeName() != null)
            entity.setEmployeeName(dto.getEmployeeName());
        if (dto.getFatherName() != null)
            entity.setFatherName(dto.getFatherName());
        if (dto.getDesignation() != null)
            entity.setDesignation(dto.getDesignation());
        if (dto.getNomineeName() != null)
            entity.setNomineeName(dto.getNomineeName());
        if (dto.getNomineeRelation() != null)
            entity.setNomineeRelation(dto.getNomineeRelation());
        if (dto.getEmployeeSignature() != null)
            entity.setEmployeeSignature(dto.getEmployeeSignature());
        if (dto.getPresentAddress() != null)
            entity.setPresentAddress(dto.getPresentAddress());
        if (dto.getPermanentAddress() != null)
            entity.setPermanentAddress(dto.getPermanentAddress());
        if (dto.getWitnessName1() != null)
            entity.setWitnessName1(dto.getWitnessName1());
        if (dto.getWitnessName2() != null)
            entity.setWitnessName2(dto.getWitnessName2());
        if (dto.getWitness1Signature() != null)
            entity.setWitness1Signature(dto.getWitness1Signature());
        if (dto.getWitness2Signature() != null)
            entity.setWitness2Signature(dto.getWitness2Signature());

        NominationDeclarationFormEntity updated =
                nominationDeclarationFormRepository.save(entity);

        return NominationDeclarationFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        NominationDeclarationFormEntity entity =
                nominationDeclarationFormRepository.findById(id)
                        .orElseThrow(() ->
                                new GeneralException("Declaration Form not found")
                        );

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        entity.setUserEntity(null);

        nominationDeclarationFormRepository.delete(entity);

        System.out.println("Declaration form deleted successfully....");
    }
}