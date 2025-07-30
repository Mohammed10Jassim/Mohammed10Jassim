package com.rkt.EmployeeOnboardingModule.mapper;

import com.rkt.EmployeeOnboardingModule.dto.EsicFormDto;
import com.rkt.EmployeeOnboardingModule.entity.EsicFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;

public class EsicFormMapper {

    public static EsicFormEntity toEntity(EsicFormDto dto, UserEntity userEntity) {
        if(dto==null) return null;
        return EsicFormEntity.builder()
                .insuranceNo(dto.getInsuranceNo())
                .name(dto.getName())
                .fhName(dto.getFhName())
                .dob(dto.getDob())
                .maritalStatus(dto.getMaritalStatus())
                .sex(dto.getSex())
                .preAddress(dto.getPreAddress())
                .prePin(dto.getPrePin())
                .preEmail(dto.getPreEmail())
                .perAddress(dto.getPerAddress())
                .perPin(dto.getPerPin())
                .perEmail(dto.getPerEmail())
                .branchOffice(dto.getBranchOffice())
                .dispensary(dto.getDispensary())
                .dateOfAppointment(dto.getDateOfAppointment())
                .nameAddress(dto.getNameAddress())
                .preInsuranceNo(dto.getPreInsuranceNo())
                .preEmployerCode(dto.getPreEmployerCode())
                .preNameAddress(dto.getPreNameAddress())
                .nameOfNominee(dto.getNameOfNominee())
                .relationWithInsured(dto.getRelationWithInsured())
                .address(dto.getAddress())
                .nameOfFamilyParticular1(dto.getNameOfFamilyParticular1())
                .dobOfFamilyParticular1(dto.getDobOfFamilyParticular1())
                .relationOfFamilyParticular1(dto.getRelationOfFamilyParticular1())
                .residingWithHim1(dto.isResidingWithHim1())
                .townOfFamilyParticular1(dto.getTownOfFamilyParticular1())
                .stateOfFamilyParticular1(dto.getStateOfFamilyParticular1())

                .nameOfFamilyParticular2(dto.getNameOfFamilyParticular2())
                .dobOfFamilyParticular2(dto.getDobOfFamilyParticular2())
                .relationOfFamilyParticular2(dto.getRelationOfFamilyParticular2())
                .residingWithHim2(dto.isResidingWithHim2())
                .townOfFamilyParticular2(dto.getTownOfFamilyParticular2())
                .stateOfFamilyParticular2(dto.getStateOfFamilyParticular2())

                .nameOfFamilyParticular3(dto.getNameOfFamilyParticular3())
                .dobOfFamilyParticular3(dto.getDobOfFamilyParticular3())
                .relationOfFamilyParticular3(dto.getRelationOfFamilyParticular3())
                .residingWithHim3(dto.isResidingWithHim3())
                .townOfFamilyParticular3(dto.getTownOfFamilyParticular3())
                .stateOfFamilyParticular3(dto.getStateOfFamilyParticular3())

                .nameOfFamilyParticular4(dto.getNameOfFamilyParticular4())
                .dobOfFamilyParticular4(dto.getDobOfFamilyParticular4())
                .relationOfFamilyParticular4(dto.getRelationOfFamilyParticular4())
                .residingWithHim4(dto.isResidingWithHim4())
                .townOfFamilyParticular4(dto.getTownOfFamilyParticular4())
                .stateOfFamilyParticular4(dto.getStateOfFamilyParticular4())

                .nameOfFamilyParticular5(dto.getNameOfFamilyParticular5())
                .dobOfFamilyParticular5(dto.getDobOfFamilyParticular5())
                .relationOfFamilyParticular5(dto.getRelationOfFamilyParticular5())
                .residingWithHim5(dto.isResidingWithHim5())
                .townOfFamilyParticular5(dto.getTownOfFamilyParticular5())
                .stateOfFamilyParticular5(dto.getStateOfFamilyParticular5())

                .userEntity(userEntity)
                .build();
    }

    public static EsicFormDto toDto(EsicFormEntity entity) {
        if(entity==null) return null;
        return EsicFormDto.builder()
                .insuranceNo(entity.getInsuranceNo())
                .name(entity.getName())
                .fhName(entity.getFhName())
                .dob(entity.getDob())
                .maritalStatus(entity.getMaritalStatus())
                .sex(entity.getSex())
                .preAddress(entity.getPreAddress())
                .prePin(entity.getPrePin())
                .preEmail(entity.getPreEmail())
                .perAddress(entity.getPerAddress())
                .perPin(entity.getPerPin())
                .perEmail(entity.getPerEmail())
                .branchOffice(entity.getBranchOffice())
                .dispensary(entity.getDispensary())
                .dateOfAppointment(entity.getDateOfAppointment())
                .nameAddress(entity.getNameAddress())
                .preInsuranceNo(entity.getPreInsuranceNo())
                .preEmployerCode(entity.getPreEmployerCode())
                .preNameAddress(entity.getPreNameAddress())
                .nameOfNominee(entity.getNameOfNominee())
                .relationWithInsured(entity.getRelationWithInsured())
                .address(entity.getAddress())
                .nameOfFamilyParticular1(entity.getNameOfFamilyParticular1())
                .dobOfFamilyParticular1(entity.getDobOfFamilyParticular1())
                .relationOfFamilyParticular1(entity.getRelationOfFamilyParticular1())
                .residingWithHim1(entity.isResidingWithHim1())
                .townOfFamilyParticular1(entity.getTownOfFamilyParticular1())
                .stateOfFamilyParticular1(entity.getStateOfFamilyParticular1())

                .nameOfFamilyParticular2(entity.getNameOfFamilyParticular2())
                .dobOfFamilyParticular2(entity.getDobOfFamilyParticular2())
                .relationOfFamilyParticular2(entity.getRelationOfFamilyParticular2())
                .residingWithHim2(entity.isResidingWithHim2())
                .townOfFamilyParticular2(entity.getTownOfFamilyParticular2())
                .stateOfFamilyParticular2(entity.getStateOfFamilyParticular2())

                .nameOfFamilyParticular3(entity.getNameOfFamilyParticular3())
                .dobOfFamilyParticular3(entity.getDobOfFamilyParticular3())
                .relationOfFamilyParticular3(entity.getRelationOfFamilyParticular3())
                .residingWithHim3(entity.isResidingWithHim3())
                .townOfFamilyParticular3(entity.getTownOfFamilyParticular3())
                .stateOfFamilyParticular3(entity.getStateOfFamilyParticular3())

                .nameOfFamilyParticular4(entity.getNameOfFamilyParticular4())
                .dobOfFamilyParticular4(entity.getDobOfFamilyParticular4())
                .relationOfFamilyParticular4(entity.getRelationOfFamilyParticular4())
                .residingWithHim4(entity.isResidingWithHim4())
                .townOfFamilyParticular4(entity.getTownOfFamilyParticular4())
                .stateOfFamilyParticular4(entity.getStateOfFamilyParticular4())

                .nameOfFamilyParticular5(entity.getNameOfFamilyParticular5())
                .dobOfFamilyParticular5(entity.getDobOfFamilyParticular5())
                .relationOfFamilyParticular5(entity.getRelationOfFamilyParticular5())
                .residingWithHim5(entity.isResidingWithHim5())
                .townOfFamilyParticular5(entity.getTownOfFamilyParticular5())
                .stateOfFamilyParticular5(entity.getStateOfFamilyParticular5())

                .userId(entity.getUserEntity().getId())
                .build();
    }
}
