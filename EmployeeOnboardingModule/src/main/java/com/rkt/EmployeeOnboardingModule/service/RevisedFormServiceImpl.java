package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.RevisedFormDto;
import com.rkt.EmployeeOnboardingModule.entity.RevisedFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;
import com.rkt.EmployeeOnboardingModule.exception.ResourceNotFoundException;
import com.rkt.EmployeeOnboardingModule.mapper.RevisedFormMapper;
import com.rkt.EmployeeOnboardingModule.repository.RevisedFormRepository;
import com.rkt.EmployeeOnboardingModule.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RevisedFormServiceImpl implements RevisedFormService {

    private final UserRepository userRepository;
    private final RevisedFormRepository revisedFormRepository;

    @Override
    public RevisedFormDto saveRevisedForm(RevisedFormDto dto) {
        UserEntity user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found with Id: " + dto.getUserId()));
        RevisedFormEntity entity = RevisedFormMapper.toEntity(dto, user);
        entity.setUserEntity(user);
        RevisedFormEntity saved = revisedFormRepository.save(entity);
        return RevisedFormMapper.toDto(saved);
    }

    @Override
    public RevisedFormDto getRevisedFormById(Long id) {
        RevisedFormEntity entity = revisedFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Revised Form Not Found with id: " + id));
        return RevisedFormMapper.toDto(entity);
    }

    @Override
    public List<RevisedFormDto> getAllRevisedForms() {
        return revisedFormRepository.findAll().stream()
                .map(RevisedFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public RevisedFormDto updateRevisedForm(Long id, RevisedFormDto dto) {
        RevisedFormEntity existing = revisedFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Revised Form Not Found with id: " + id));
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
        return RevisedFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteRevisedFormById(Long id) {
        RevisedFormEntity entity = revisedFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Revised Form Not Found with id: " + id));
        UserEntity userEntity = entity.getUserEntity();
        if (userEntity != null) {
            userEntity.setRevisedFormEntity(null); // if bidirectional
        }
        entity.setUserEntity(null);
        revisedFormRepository.deleteById(id);
    }
}
