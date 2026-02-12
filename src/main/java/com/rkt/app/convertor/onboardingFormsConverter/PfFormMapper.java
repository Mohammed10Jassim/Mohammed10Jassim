package com.rkt.app.convertor.onboardingFormsConverter;

import com.rkt.app.dto.onboardingForms.PfFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.PfFormEntity;

public class PfFormMapper {

    public static PfFormDto toDto(PfFormEntity entity) {
        if (entity == null) return null;

        return PfFormDto.builder()
                .name(entity.getName())
                .dob(entity.getDob())
                .fhName(entity.getFhName())
                .relationship(entity.getRelationship())
                .gender(entity.getGender())
                .mobile(entity.getMobile())
                .email(entity.getEmail())
                .earlierPfMember(entity.isEarlierPfMember())
                .earlierPensionMember(entity.isEarlierPensionMember())
                .uan(entity.getUan())
                .dateOfExit(entity.getDateOfExit())
                .schemeCertificateNumber(entity.getSchemeCertificateNumber())
                .ppoNumber(entity.getPpoNumber())
                .internationalWorker(entity.isInternationalWorker())
                .countryOfOrigin(entity.getCountryOfOrigin())
                .passportNumber(entity.getPassportNumber())
                .passportValidFrom(entity.getPassportValidFrom())
                .passportValidTo(entity.getPassportValidTo())
                .educationalQualification(entity.getEducationalQualification())
                .maritalStatus(entity.getMaritalStatus())
                .speciallyAble(entity.isSpeciallyAble())
                .speciallyAbleCategory(entity.getSpeciallyAbleCategory())
                .bankName(entity.getBankName())
                .bankNumber(entity.getBankNumber())
                .bankRemarks(entity.getBankRemarks())
                .aadharName(entity.getAadharName())
                .aadharNumber(entity.getAadharNumber())
                .aadharRemarks(entity.getAadharRemarks())
                .panName(entity.getPanName())
                .panNumber(entity.getPanNumber())
                .panRemarks(entity.getPanRemarks())
                .passportName(entity.getPassportName())
                .passportRemarks(entity.getPassportRemarks())
                .drivingLicenceName(entity.getDrivingLicenceName())
                .drivingLicenceNumber(entity.getDrivingLicenceNumber())
                .drivingLicenceRemarks(entity.getDrivingLicenceRemarks())
                .esicCardName(entity.getEsicCardName())
                .esicCardNumber(entity.getEsicCardNumber())
                .esicCardRemarks(entity.getEsicCardRemarks())
                .build();
    }

    public static PfFormEntity toEntity(PfFormDto dto, UserEntity user) {
        if (dto == null) return null;

        return PfFormEntity.builder()
                .name(dto.getName())
                .dob(dto.getDob())
                .fhName(dto.getFhName())
                .relationship(dto.getRelationship())
                .gender(dto.getGender())
                .mobile(dto.getMobile())
                .email(dto.getEmail())
                .earlierPfMember(dto.isEarlierPfMember())
                .earlierPensionMember(dto.isEarlierPensionMember())
                .uan(dto.getUan())
                .dateOfExit(dto.getDateOfExit())
                .schemeCertificateNumber(dto.getSchemeCertificateNumber())
                .ppoNumber(dto.getPpoNumber())
                .internationalWorker(dto.isInternationalWorker())
                .countryOfOrigin(dto.getCountryOfOrigin())
                .passportNumber(dto.getPassportNumber())
                .passportValidFrom(dto.getPassportValidFrom())
                .passportValidTo(dto.getPassportValidTo())
                .educationalQualification(dto.getEducationalQualification())
                .maritalStatus(dto.getMaritalStatus())
                .speciallyAble(dto.isSpeciallyAble())
                .speciallyAbleCategory(dto.getSpeciallyAbleCategory())
                .bankName(dto.getBankName())
                .bankNumber(dto.getBankNumber())
                .bankRemarks(dto.getBankRemarks())
                .aadharName(dto.getAadharName())
                .aadharNumber(dto.getAadharNumber())
                .aadharRemarks(dto.getAadharRemarks())
                .panName(dto.getPanName())
                .panNumber(dto.getPanNumber())
                .panRemarks(dto.getPanRemarks())
                .passportName(dto.getPassportName())
                .passportRemarks(dto.getPassportRemarks())
                .drivingLicenceName(dto.getDrivingLicenceName())
                .drivingLicenceNumber(dto.getDrivingLicenceNumber())
                .drivingLicenceRemarks(dto.getDrivingLicenceRemarks())
                .esicCardName(dto.getEsicCardName())
                .esicCardNumber(dto.getEsicCardNumber())
                .esicCardRemarks(dto.getEsicCardRemarks())
                .userEntity(user)
                .build();
    }
}


