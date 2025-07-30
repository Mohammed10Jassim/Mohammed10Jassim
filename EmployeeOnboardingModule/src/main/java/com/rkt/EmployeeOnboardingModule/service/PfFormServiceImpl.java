package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.PfFormDto;
import com.rkt.EmployeeOnboardingModule.entity.PaymentGratuityFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.PfFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;
import com.rkt.EmployeeOnboardingModule.exception.ResourceNotFoundException;
import com.rkt.EmployeeOnboardingModule.mapper.PfFormMapper;
import com.rkt.EmployeeOnboardingModule.repository.PfFormRepository;
import com.rkt.EmployeeOnboardingModule.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PfFormServiceImpl implements PfFormService {

    private final UserRepository userRepository;
    private final PfFormRepository pfFormRepository;

    @Override
    public PfFormDto savePfForm(PfFormDto dto) {
       UserEntity userEntity = userRepository.findById(dto.getUserId())
               .orElseThrow(()->new ResourceNotFoundException("User Not Found with the ID : "+dto.getUserId()));
        PfFormEntity pfFormEntity = PfFormMapper.toEntity(dto,userEntity);
        pfFormEntity.setUserEntity(userEntity);
        PfFormEntity saved = pfFormRepository.save(pfFormEntity);
        return PfFormMapper.toDto(saved);
    }

    @Override
    public PfFormDto getPfFormById(Long id) {
        PfFormEntity entity = pfFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PF Form Not Found with id: " + id));
        return PfFormMapper.toDto(entity);
    }

    @Override
    public List<PfFormDto> getAllPfForms() {
        return pfFormRepository.findAll().stream()
                .map(PfFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PfFormDto updatePfForm(Long id, PfFormDto dto) {
        PfFormEntity existing = pfFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PF Form Not Found with id: " + id));
        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getDob() != null) existing.setDob(dto.getDob());
        if (dto.getFhName() != null) existing.setFhName(dto.getFhName());
        if (dto.getRelationship() != null) existing.setRelationship(dto.getRelationship());
        if (dto.getGender() != null) existing.setGender(dto.getGender());
        if (dto.getMobile() != null) existing.setMobile(dto.getMobile());
        if (dto.getEmail() != null) existing.setEmail(dto.getEmail());
        existing.setEarlierPfMember(dto.isEarlierPfMember());
        existing.setEarlierPensionMember(dto.isEarlierPensionMember());
        existing.setUan(dto.getUan());
        if (dto.getDateOfExit() != null) existing.setDateOfExit(dto.getDateOfExit());
        existing.setSchemeCertificateNumber(dto.getSchemeCertificateNumber());
        existing.setPpoNumber(dto.getPpoNumber());
        existing.setInternationalWorker(dto.isInternationalWorker());
        if (dto.getCountryOfOrigin() != null) existing.setCountryOfOrigin(dto.getCountryOfOrigin());
        existing.setPassportNumber(dto.getPassportNumber());
        if (dto.getPassportValidFrom() != null) existing.setPassportValidFrom(dto.getPassportValidFrom());
        if (dto.getPassportValidTo() != null) existing.setPassportValidTo(dto.getPassportValidTo());
        if (dto.getEducationalQualification() != null) existing.setEducationalQualification(dto.getEducationalQualification());
        if (dto.getMaritalStatus() != null) existing.setMaritalStatus(dto.getMaritalStatus());
        existing.setSpeciallyAble(dto.isSpeciallyAble());
        if (dto.getSpeciallyAbleCategory() != null) existing.setSpeciallyAbleCategory(dto.getSpeciallyAbleCategory());
        if (dto.getBankName() != null) existing.setBankName(dto.getBankName());
        existing.setBankNumber(dto.getBankNumber());
        if (dto.getBankRemarks() != null) existing.setBankRemarks(dto.getBankRemarks());
        if (dto.getAadharName() != null) existing.setAadharName(dto.getAadharName());
        existing.setAadharNumber(dto.getAadharNumber());
        if (dto.getAadharRemarks() != null) existing.setAadharRemarks(dto.getAadharRemarks());
        if (dto.getPanName() != null) existing.setPanName(dto.getPanName());
        if (dto.getPanNumber() != null) existing.setPanNumber(dto.getPanNumber());
        if (dto.getPanRemarks() != null) existing.setPanRemarks(dto.getPanRemarks());
        if (dto.getPassportName() != null) existing.setPassportName(dto.getPassportName());
        if (dto.getPassportNumber2() != null) existing.setPassportNumber2(dto.getPassportNumber2());
        if (dto.getPassportRemarks() != null) existing.setPassportRemarks(dto.getPassportRemarks());
        if (dto.getDrivingLicenceName() != null) existing.setDrivingLicenceName(dto.getDrivingLicenceName());
        if (dto.getDrivingLicenceNumber() != null) existing.setDrivingLicenceNumber(dto.getDrivingLicenceNumber());
        if (dto.getDrivingLicenceRemarks() != null) existing.setDrivingLicenceRemarks(dto.getDrivingLicenceRemarks());
        if (dto.getElectionCardName() != null) existing.setElectionCardName(dto.getElectionCardName());
        if (dto.getElectionCardNumber() != null) existing.setElectionCardNumber(dto.getElectionCardNumber());
        if (dto.getElectionCardRemarks() != null) existing.setElectionCardRemarks(dto.getElectionCardRemarks());
        if (dto.getRationCardName() != null) existing.setRationCardName(dto.getRationCardName());
        if (dto.getRationCardNumber() != null) existing.setRationCardNumber(dto.getRationCardNumber());
        if (dto.getRationCardRemarks() != null) existing.setRationCardRemarks(dto.getRationCardRemarks());
        if (dto.getEsicCardName() != null) existing.setEsicCardName(dto.getEsicCardName());
        if (dto.getEsicCardNumber() != null) existing.setEsicCardNumber(dto.getEsicCardNumber());
        if (dto.getEsicCardRemarks() != null) existing.setEsicCardRemarks(dto.getEsicCardRemarks());
        PfFormEntity updated = pfFormRepository.save(existing);
        return PfFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deletePfFormById(Long id) {
        PfFormEntity entity = pfFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PF Form Not Found with id: " + id));
        UserEntity userEntity = entity.getUserEntity();
        if (userEntity != null) {
            userEntity.setPfFormEntity(null); // if bidirectional
        }
        entity.setUserEntity(null);
        pfFormRepository.deleteById(id);
    }
}
