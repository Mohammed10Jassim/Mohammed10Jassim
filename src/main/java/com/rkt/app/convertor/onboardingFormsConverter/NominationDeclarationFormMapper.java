package com.rkt.app.convertor.onboardingFormsConverter;

import com.rkt.app.dto.onboardingForms.NominationDeclarationFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.NominationDeclarationFormEntity;

public class NominationDeclarationFormMapper {

    private NominationDeclarationFormMapper() {}

    public static NominationDeclarationFormEntity toEntity(
            NominationDeclarationFormDto dto,
            UserEntity user
    ) {
        if (dto == null) return null;

        return NominationDeclarationFormEntity.builder()
                .employeeName(dto.getEmployeeName())
                .fatherName(dto.getFatherName())
                .designation(dto.getDesignation())
                .nomineeName(dto.getNomineeName())
                .nomineeRelation(dto.getNomineeRelation())
                .employeeSignature(dto.getEmployeeSignature())
                .presentAddress(dto.getPresentAddress())
                .permanentAddress(dto.getPermanentAddress())
                .witnessName1(dto.getWitnessName1())
                .witnessName2(dto.getWitnessName2())
                .witness1Signature(dto.getWitness1Signature())
                .witness2Signature(dto.getWitness2Signature())
                .userEntity(user)
                .build();
    }

    public static NominationDeclarationFormDto toDto(
            NominationDeclarationFormEntity entity
    ) {
        if (entity == null) return null;

        return NominationDeclarationFormDto.builder()
                .employeeName(entity.getEmployeeName())
                .fatherName(entity.getFatherName())
                .designation(entity.getDesignation())
                .nomineeName(entity.getNomineeName())
                .nomineeRelation(entity.getNomineeRelation())
                .employeeSignature(entity.getEmployeeSignature())
                .presentAddress(entity.getPresentAddress())
                .permanentAddress(entity.getPermanentAddress())
                .witnessName1(entity.getWitnessName1())
                .witnessName2(entity.getWitnessName2())
                .witness1Signature(entity.getWitness1Signature())
                .witness2Signature(entity.getWitness2Signature())
                .build();
    }
}
