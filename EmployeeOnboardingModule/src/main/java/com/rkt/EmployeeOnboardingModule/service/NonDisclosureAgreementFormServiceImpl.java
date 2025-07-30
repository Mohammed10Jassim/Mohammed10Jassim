package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.NonDisclosureAgreementFormDto;
import com.rkt.EmployeeOnboardingModule.entity.NonDisclosureAgreementFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;
import com.rkt.EmployeeOnboardingModule.exception.ResourceNotFoundException;
import com.rkt.EmployeeOnboardingModule.mapper.NonDisclosureAgreementFormMapper;
import com.rkt.EmployeeOnboardingModule.repository.NonDisclosureAgreementFormRepository;
import com.rkt.EmployeeOnboardingModule.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class NonDisclosureAgreementFormServiceImpl implements NonDisclosureAgreementFormService {

    private final UserRepository userRepository;
    private final NonDisclosureAgreementFormRepository ndaFormRepository;

    @Override
    public NonDisclosureAgreementFormDto saveNonDisclosureAgreementForm(NonDisclosureAgreementFormDto dto) {
      UserEntity userEntity = userRepository.findById(dto.getUserId()).
              orElseThrow(() -> new ResourceNotFoundException("User not Fount with the ID : "+dto.getUserId()));
      NonDisclosureAgreementFormEntity nonDisclosureAgreementFormEntity = NonDisclosureAgreementFormMapper.toEntity(dto,userEntity);
      nonDisclosureAgreementFormEntity.setUserEntity(userEntity);
      NonDisclosureAgreementFormEntity savedUser = ndaFormRepository.save(nonDisclosureAgreementFormEntity);
      return NonDisclosureAgreementFormMapper.toDto(savedUser);
    }

    @Override
    public NonDisclosureAgreementFormDto getNonDisclosureAgreementFormById(Long id) {

        NonDisclosureAgreementFormEntity nonDisclosureAgreementFormEntity = ndaFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Form Not Found with the Id : "+id));

           return NonDisclosureAgreementFormMapper.toDto(nonDisclosureAgreementFormEntity);
    }

    @Override
    public List<NonDisclosureAgreementFormDto> getAllNonDisclosureAgreementForms() {

        return ndaFormRepository.findAll().stream().map(NonDisclosureAgreementFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public NonDisclosureAgreementFormDto updateNonDisclosureAgreementForm(Long id, NonDisclosureAgreementFormDto dto) {
        NonDisclosureAgreementFormEntity existing = ndaFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Non Disclosure Agreement Form Not Found with id: " + id));

        if (dto.getAgreementDate() != null) existing.setAgreementDate(dto.getAgreementDate());
        if (dto.getCompanyName() != null) existing.setCompanyName(dto.getCompanyName());
        if (dto.getEmployeeName() != null) existing.setEmployeeName(dto.getEmployeeName());
        if (dto.getSignedDate() != null) existing.setSignedDate(dto.getSignedDate());
        if (dto.getCompanySignature() != null) existing.setCompanySignature(dto.getCompanySignature());
        if (dto.getEmployeeSignature() != null) existing.setEmployeeSignature(dto.getEmployeeSignature());

        NonDisclosureAgreementFormEntity updated = ndaFormRepository.save(existing);
        return NonDisclosureAgreementFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteNonDisclosureAgreementFormById(Long id) {

        NonDisclosureAgreementFormEntity nonDisclosureAgreementFormEntity = ndaFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Form Not Found with the ID : "+id));
        UserEntity userEntity = nonDisclosureAgreementFormEntity.getUserEntity();
        if(userEntity!=null)
        {
            userEntity.setNonDisclosureAgreementFormEntity(null);
        }
        nonDisclosureAgreementFormEntity.setUserEntity(null);
        ndaFormRepository.deleteById(id);
        System.out.println("Form Deleted with the ID : "+id);
    }
}
