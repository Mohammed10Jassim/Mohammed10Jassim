package com.rkt.EmployeeOnboardingModule.mapper;

import com.rkt.EmployeeOnboardingModule.dto.PaymentGratuityFormDto;
import com.rkt.EmployeeOnboardingModule.entity.PaymentGratuityFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;

public class PaymentGratuityFormMapper {

    public static PaymentGratuityFormDto toDto(PaymentGratuityFormEntity entity) {
        if (entity == null) return null;

        return PaymentGratuityFormDto.builder()
                .establishmentNameAddress(entity.getEstablishmentNameAddress())
                .noticeDate(entity.getNoticeDate())
                .employeeName(entity.getEmployeeName())

                .nomineeName1(entity.getNomineeName1())
                .nomineeName2(entity.getNomineeName2())
                .nomineeName3(entity.getNomineeName3())

                .nomineeRelation1(entity.getNomineeRelation1())
                .nomineeRelation2(entity.getNomineeRelation2())
                .nomineeRelation3(entity.getNomineeRelation3())

                .nomineeAge1(entity.getNomineeAge1())
                .nomineeAge2(entity.getNomineeAge2())
                .nomineeAge3(entity.getNomineeAge3())

                .nomineeShare1(entity.getNomineeShare1())
                .nomineeShare2(entity.getNomineeShare2())
                .nomineeShare3(entity.getNomineeShare3())

                .sex(entity.getSex())
                .religion(entity.getReligion())
                .martialStatus(entity.getMartialStatus())
                .departmentOrBranch(entity.getDepartmentOrBranch())
                .postHeldWithTicketNumber(entity.getPostHeldWithTicketNumber())
                .dateOfAppointment(entity.getDateOfAppointment())

                .village(entity.getVillage())
                .thana(entity.getThana())
                .subDivision(entity.getSubDivision())
                .postOffice(entity.getPostOffice())
                .district(entity.getDistrict())
                .state(entity.getState())
                .place(entity.getPlace())

                .signature(entity.getSignature())
                .witnessNameAndAddress1(entity.getWitnessNameAndAddress1())
                .witnessNameAndAddress2(entity.getWitnessNameAndAddress2())
                .witness1Signature(entity.getWitness1Signature())
                .witness2Signature(entity.getWitness2Signature())

                .employerReferenceNumber(entity.getEmployerReferenceNumber())
                .date(entity.getDate())
                .employeeAcknowledgedDate(entity.getEmployeeAcknowledgedDate())
                .employeeSignature(entity.getEmployeeSignature())

                .isEmployeeReference(entity.isEmployeeReference())
                .referenceNo(entity.getReferenceNo())
                .userId(entity.getUserEntity() != null ? entity.getUserEntity().getId() : null)
                .build();
    }

    public static PaymentGratuityFormEntity toEntity(PaymentGratuityFormDto dto, UserEntity userEntity) {
        if (dto == null) return null;

        return PaymentGratuityFormEntity.builder()
                .establishmentNameAddress(dto.getEstablishmentNameAddress())
                .noticeDate(dto.getNoticeDate())
                .employeeName(dto.getEmployeeName())

                .nomineeName1(dto.getNomineeName1())
                .nomineeName2(dto.getNomineeName2())
                .nomineeName3(dto.getNomineeName3())

                .nomineeRelation1(dto.getNomineeRelation1())
                .nomineeRelation2(dto.getNomineeRelation2())
                .nomineeRelation3(dto.getNomineeRelation3())

                .nomineeAge1(dto.getNomineeAge1())
                .nomineeAge2(dto.getNomineeAge2())
                .nomineeAge3(dto.getNomineeAge3())

                .nomineeShare1(dto.getNomineeShare1())
                .nomineeShare2(dto.getNomineeShare2())
                .nomineeShare3(dto.getNomineeShare3())

                .sex(dto.getSex())
                .religion(dto.getReligion())
                .martialStatus(dto.getMartialStatus())
                .departmentOrBranch(dto.getDepartmentOrBranch())
                .postHeldWithTicketNumber(dto.getPostHeldWithTicketNumber())
                .dateOfAppointment(dto.getDateOfAppointment())

                .village(dto.getVillage())
                .thana(dto.getThana())
                .subDivision(dto.getSubDivision())
                .postOffice(dto.getPostOffice())
                .district(dto.getDistrict())
                .state(dto.getState())
                .place(dto.getPlace())

                .signature(dto.getSignature())
                .witnessNameAndAddress1(dto.getWitnessNameAndAddress1())
                .witnessNameAndAddress2(dto.getWitnessNameAndAddress2())
                .witness1Signature(dto.getWitness1Signature())
                .witness2Signature(dto.getWitness2Signature())

                .employerReferenceNumber(dto.getEmployerReferenceNumber())
                .date(dto.getDate())
                .employeeAcknowledgedDate(dto.getEmployeeAcknowledgedDate())
                .employeeSignature(dto.getEmployeeSignature())

                .isEmployeeReference(dto.isEmployeeReference())
                .referenceNo(dto.getReferenceNo())
                .userEntity(userEntity)
                .build();
    }
}
