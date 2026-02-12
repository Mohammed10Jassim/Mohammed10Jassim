package com.rkt.app.convertor.onboardingFormsConverter;

import com.rkt.app.dto.onboardingForms.NonDisclosureAgreementFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.NonDisclosureAgreementFormEntity;

public class NonDisclosureAgreementFormMapper {

    private NonDisclosureAgreementFormMapper() {}

    public static NonDisclosureAgreementFormEntity toEntity(
            NonDisclosureAgreementFormDto dto,
            UserEntity user
    ) {
        if (dto == null) return null;

        return NonDisclosureAgreementFormEntity.builder()
                .agreementDate(dto.getAgreementDate())
                .companyName(dto.getCompanyName())
                .companyAddress(dto.getCompanyAddress())
                .employeeName(dto.getEmployeeName())
                .signedDate(dto.getSignedDate())
                .companySignature(dto.getCompanySignature())
                .employeeSignature(dto.getEmployeeSignature())
                .userEntity(user)
                .build();
    }

    public static NonDisclosureAgreementFormDto toDto(
            NonDisclosureAgreementFormEntity entity
    ) {
        if (entity == null) return null;

        return NonDisclosureAgreementFormDto.builder()
                .agreementDate(entity.getAgreementDate())
                .companyName(entity.getCompanyName())
                .companyAddress(entity.getCompanyAddress())
                .employeeName(entity.getEmployeeName())
                .signedDate(entity.getSignedDate())
                .companySignature(entity.getCompanySignature())
                .employeeSignature(entity.getEmployeeSignature())
                .build();
    }
}

