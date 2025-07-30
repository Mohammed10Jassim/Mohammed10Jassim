package com.rkt.EmployeeOnboardingModule.mapper;

import com.rkt.EmployeeOnboardingModule.dto.NonDisclosureAgreementFormDto;
import com.rkt.EmployeeOnboardingModule.entity.NonDisclosureAgreementFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;

public class NonDisclosureAgreementFormMapper {

    public static NonDisclosureAgreementFormDto toDto(NonDisclosureAgreementFormEntity entity) {
        if (entity == null) return null;

        return NonDisclosureAgreementFormDto.builder()
                .agreementDate(entity.getAgreementDate())
                .companyName(entity.getCompanyName())
                .employeeName(entity.getEmployeeName())
                .signedDate(entity.getSignedDate())
                .companySignature(entity.getCompanySignature())
                .employeeSignature(entity.getEmployeeSignature())
                .userId(entity.getUserEntity() != null ? entity.getUserEntity().getId() : null)
                .build();
    }

    public static NonDisclosureAgreementFormEntity toEntity(NonDisclosureAgreementFormDto dto, UserEntity userEntity) {
        if (dto == null) return null;

        return NonDisclosureAgreementFormEntity.builder()
                .agreementDate(dto.getAgreementDate())
                .companyName(dto.getCompanyName())
                .employeeName(dto.getEmployeeName())
                .signedDate(dto.getSignedDate())
                .companySignature(dto.getCompanySignature())
                .employeeSignature(dto.getEmployeeSignature())
                .userEntity(userEntity)
                .build();
    }
}
