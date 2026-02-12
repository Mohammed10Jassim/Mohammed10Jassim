package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.convertor.onboardingFormsConverter.EsicFormMapper;
import com.rkt.app.dto.onboardingForms.EsicFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.EsicFormEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.repository.onboardingFormsRepository.EsicFormRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.EsicFormService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import com.rkt.app.serviceImpl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EsicFormServiceImpl implements EsicFormService {

    private final EsicFormRepository esicFormRepository;
    private final UserService userService;
    private final UserOnboardingStatusService userOnboardingStatusService;

    @Override
    @Transactional
    public EsicFormDto saveEsicForm(EsicFormDto dto) {

        UserEntity user = userService.getUserByToken();

        if (esicFormRepository.existsByUserEntity(user)) {
            throw new GeneralException("ESIC Form already submitted for this user");
        }

        EsicFormEntity entity = EsicFormMapper.toEntity(dto, user);
        EsicFormEntity saved = esicFormRepository.save(entity);

        userOnboardingStatusService.markCompleted(
                user.getId(),
                OnboardingFormKey.ESIC
        );

        return EsicFormMapper.toDto(saved);
    }

    @Override
    public EsicFormDto getEsicFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        EsicFormEntity entity = esicFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("ESIC Form not found"));

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        return EsicFormMapper.toDto(entity);
    }

    @Override
    public List<EsicFormDto> getAllEsicForms() {

        return esicFormRepository.findAll().stream()
                .map(EsicFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public EsicFormDto updateEsicForm(Long id, EsicFormDto dto) {

        UserEntity user = userService.getUserByToken();

        EsicFormEntity existing = esicFormRepository.findById(id)
                .orElseThrow(() ->
                        new GeneralException("ESIC Form not found"));

        if (!existing.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        if (dto.getInsuranceNo() != null) existing.setInsuranceNo(dto.getInsuranceNo());
        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getFhName() != null) existing.setFhName(dto.getFhName());
        if (dto.getDob() != null) existing.setDob(dto.getDob());
        if (dto.getMaritalStatus() != null) existing.setMaritalStatus(dto.getMaritalStatus());
        if (dto.getSex() != null) existing.setSex(dto.getSex());

        // Present Address
        if (dto.getPreAddress() != null) existing.setPreAddress(dto.getPreAddress());
        if (dto.getPrePin() != null) existing.setPrePin(dto.getPrePin());
        if (dto.getPreEmail() != null) existing.setPreEmail(dto.getPreEmail());

        // Permanent Address
        if (dto.getPerAddress() != null) existing.setPerAddress(dto.getPerAddress());
        if (dto.getPerPin() != null) existing.setPerPin(dto.getPerPin());
        if (dto.getPerEmail() != null) existing.setPerEmail(dto.getPerEmail());

        if (dto.getBranchOffice() != null) existing.setBranchOffice(dto.getBranchOffice());
        if (dto.getDispensary() != null) existing.setDispensary(dto.getDispensary());

        // Employer Details
        if (dto.getDateOfAppointment() != null)
            existing.setDateOfAppointment(dto.getDateOfAppointment());
        if (dto.getNameAddress() != null)
            existing.setNameAddress(dto.getNameAddress());
        if (dto.getPreInsuranceNo() != null)
            existing.setPreInsuranceNo(dto.getPreInsuranceNo());
        if (dto.getPreEmployerCode() != null)
            existing.setPreEmployerCode(dto.getPreEmployerCode());
        if (dto.getPreNameAddress() != null)
            existing.setPreNameAddress(dto.getPreNameAddress());

        // Nominee Details
        if (dto.getNameOfNominee() != null)
            existing.setNameOfNominee(dto.getNameOfNominee());
        if (dto.getRelationWithInsured() != null)
            existing.setRelationWithInsured(dto.getRelationWithInsured());
        if (dto.getAddress() != null)
            existing.setAddress(dto.getAddress());

        // Family Particular 1
        if (dto.getNameOfFamilyParticular1() != null)
            existing.setNameOfFamilyParticular1(dto.getNameOfFamilyParticular1());
        if (dto.getDobOfFamilyParticular1() != null)
            existing.setDobOfFamilyParticular1(dto.getDobOfFamilyParticular1());
        if (dto.getRelationOfFamilyParticular1() != null)
            existing.setRelationOfFamilyParticular1(dto.getRelationOfFamilyParticular1());
        existing.setResidingWithHim1(dto.isResidingWithHim1());
        if (dto.getTownOfFamilyParticular1() != null)
            existing.setTownOfFamilyParticular1(dto.getTownOfFamilyParticular1());
        if (dto.getStateOfFamilyParticular1() != null)
            existing.setStateOfFamilyParticular1(dto.getStateOfFamilyParticular1());

        // Family Particular 2
        if (dto.getNameOfFamilyParticular2() != null)
            existing.setNameOfFamilyParticular2(dto.getNameOfFamilyParticular2());
        if (dto.getDobOfFamilyParticular2() != null)
            existing.setDobOfFamilyParticular2(dto.getDobOfFamilyParticular2());
        if (dto.getRelationOfFamilyParticular2() != null)
            existing.setRelationOfFamilyParticular2(dto.getRelationOfFamilyParticular2());
        existing.setResidingWithHim2(dto.isResidingWithHim2());
        if (dto.getTownOfFamilyParticular2() != null)
            existing.setTownOfFamilyParticular2(dto.getTownOfFamilyParticular2());
        if (dto.getStateOfFamilyParticular2() != null)
            existing.setStateOfFamilyParticular2(dto.getStateOfFamilyParticular2());

        // Family Particular 3
        if (dto.getNameOfFamilyParticular3() != null)
            existing.setNameOfFamilyParticular3(dto.getNameOfFamilyParticular3());
        if (dto.getDobOfFamilyParticular3() != null)
            existing.setDobOfFamilyParticular3(dto.getDobOfFamilyParticular3());
        if (dto.getRelationOfFamilyParticular3() != null)
            existing.setRelationOfFamilyParticular3(dto.getRelationOfFamilyParticular3());
        existing.setResidingWithHim3(dto.isResidingWithHim3());
        if (dto.getTownOfFamilyParticular3() != null)
            existing.setTownOfFamilyParticular3(dto.getTownOfFamilyParticular3());
        if (dto.getStateOfFamilyParticular3() != null)
            existing.setStateOfFamilyParticular3(dto.getStateOfFamilyParticular3());

        // Family Particular 4
        if (dto.getNameOfFamilyParticular4() != null)
            existing.setNameOfFamilyParticular4(dto.getNameOfFamilyParticular4());
        if (dto.getDobOfFamilyParticular4() != null)
            existing.setDobOfFamilyParticular4(dto.getDobOfFamilyParticular4());
        if (dto.getRelationOfFamilyParticular4() != null)
            existing.setRelationOfFamilyParticular4(dto.getRelationOfFamilyParticular4());
        existing.setResidingWithHim4(dto.isResidingWithHim4());
        if (dto.getTownOfFamilyParticular4() != null)
            existing.setTownOfFamilyParticular4(dto.getTownOfFamilyParticular4());
        if (dto.getStateOfFamilyParticular4() != null)
            existing.setStateOfFamilyParticular4(dto.getStateOfFamilyParticular4());

        // Family Particular 5
        if (dto.getNameOfFamilyParticular5() != null)
            existing.setNameOfFamilyParticular5(dto.getNameOfFamilyParticular5());
        if (dto.getDobOfFamilyParticular5() != null)
            existing.setDobOfFamilyParticular5(dto.getDobOfFamilyParticular5());
        if (dto.getRelationOfFamilyParticular5() != null)
            existing.setRelationOfFamilyParticular5(dto.getRelationOfFamilyParticular5());
        existing.setResidingWithHim5(dto.isResidingWithHim5());
        if (dto.getTownOfFamilyParticular5() != null)
            existing.setTownOfFamilyParticular5(dto.getTownOfFamilyParticular5());
        if (dto.getStateOfFamilyParticular5() != null)
            existing.setStateOfFamilyParticular5(dto.getStateOfFamilyParticular5());

        EsicFormEntity updated = esicFormRepository.save(existing);

        userOnboardingStatusService.markCompleted(
                user.getId(),
                OnboardingFormKey.ESIC
        );

        return EsicFormMapper.toDto(updated);
    }


    @Override
    @Transactional
    public void deleteFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        EsicFormEntity entity = esicFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("ESIC Form not found"));

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        entity.setUserEntity(null);

        esicFormRepository.delete(entity);

        System.out.println("ESIC form deleted successfully....");
    }
}
