package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.PaymentGratuityFormDto;
import com.rkt.EmployeeOnboardingModule.entity.PaymentGratuityFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;
import com.rkt.EmployeeOnboardingModule.exception.ResourceNotFoundException;
import com.rkt.EmployeeOnboardingModule.mapper.PaymentGratuityFormMapper;
import com.rkt.EmployeeOnboardingModule.repository.PaymentGratuityFormRepository;
import com.rkt.EmployeeOnboardingModule.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentGratuityFormServiceImpl implements PaymentGratuityFormService {

    private final UserRepository userRepository;
    private final PaymentGratuityFormRepository paymentGratuityFormRepository;

    @Override
    public PaymentGratuityFormDto savePaymentGratuityForm(PaymentGratuityFormDto dto) {

        UserEntity userEntity = userRepository.findById(dto.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User Not FOUND WITH THE ID : "+ dto.getUserId()));
        PaymentGratuityFormEntity paymentGratuityFormEntity = PaymentGratuityFormMapper.toEntity(dto,userEntity);
        paymentGratuityFormEntity.setUserEntity(userEntity);
        PaymentGratuityFormEntity saved =  paymentGratuityFormRepository.save(paymentGratuityFormEntity);
        return PaymentGratuityFormMapper.toDto(saved);

    }

    @Override
    public PaymentGratuityFormDto getPaymentGratuityFormById(Long id) {

        PaymentGratuityFormEntity entity =  paymentGratuityFormRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Form Not Found With the ID : "+id));
        return PaymentGratuityFormMapper.toDto(entity);

    }

    @Override
    public List<PaymentGratuityFormDto> getAllPaymentGratuityForms() {

            return paymentGratuityFormRepository.findAll().stream().map(PaymentGratuityFormMapper::toDto)
                    .collect(Collectors.toList());
    }

    @Override
    public PaymentGratuityFormDto updatePaymentGratuityForm(Long id, PaymentGratuityFormDto dto) {
        PaymentGratuityFormEntity existing = paymentGratuityFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment Gratuity Form Not Found with id: " + id));
        if (dto.getEstablishmentNameAddress() != null) existing.setEstablishmentNameAddress(dto.getEstablishmentNameAddress());
        if (dto.getNoticeDate() != null) existing.setNoticeDate(dto.getNoticeDate());
        if (dto.getEmployeeName() != null) existing.setEmployeeName(dto.getEmployeeName());
        if (dto.getNomineeName1() != null) existing.setNomineeName1(dto.getNomineeName1());
        if (dto.getNomineeName2() != null) existing.setNomineeName2(dto.getNomineeName2());
        if (dto.getNomineeName3() != null) existing.setNomineeName3(dto.getNomineeName3());
        if (dto.getNomineeRelation1() != null) existing.setNomineeRelation1(dto.getNomineeRelation1());
        if (dto.getNomineeRelation2() != null) existing.setNomineeRelation2(dto.getNomineeRelation2());
        if (dto.getNomineeRelation3() != null) existing.setNomineeRelation3(dto.getNomineeRelation3());
        existing.setNomineeAge1(dto.getNomineeAge1());
        existing.setNomineeAge2(dto.getNomineeAge2());
        existing.setNomineeAge3(dto.getNomineeAge3());
        existing.setNomineeShare1(dto.getNomineeShare1());
        existing.setNomineeShare2(dto.getNomineeShare2());
        existing.setNomineeShare3(dto.getNomineeShare3());
        if (dto.getSex() != null) existing.setSex(dto.getSex());
        if (dto.getReligion() != null) existing.setReligion(dto.getReligion());
        if (dto.getMartialStatus() != null) existing.setMartialStatus(dto.getMartialStatus());
        if (dto.getDepartmentOrBranch() != null) existing.setDepartmentOrBranch(dto.getDepartmentOrBranch());
        if (dto.getPostHeldWithTicketNumber() != null) existing.setPostHeldWithTicketNumber(dto.getPostHeldWithTicketNumber());
        if (dto.getDateOfAppointment() != null) existing.setDateOfAppointment(dto.getDateOfAppointment());
        if (dto.getVillage() != null) existing.setVillage(dto.getVillage());
        if (dto.getThana() != null) existing.setThana(dto.getThana());
        if (dto.getSubDivision() != null) existing.setSubDivision(dto.getSubDivision());
        if (dto.getPostOffice() != null) existing.setPostOffice(dto.getPostOffice());
        if (dto.getDistrict() != null) existing.setDistrict(dto.getDistrict());
        if (dto.getState() != null) existing.setState(dto.getState());
        if (dto.getPlace() != null) existing.setPlace(dto.getPlace());
        if (dto.getSignature() != null) existing.setSignature(dto.getSignature());
        if (dto.getWitnessNameAndAddress1() != null) existing.setWitnessNameAndAddress1(dto.getWitnessNameAndAddress1());
        if (dto.getWitnessNameAndAddress2() != null) existing.setWitnessNameAndAddress2(dto.getWitnessNameAndAddress2());
        if (dto.getWitness1Signature() != null) existing.setWitness1Signature(dto.getWitness1Signature());
        if (dto.getWitness2Signature() != null) existing.setWitness2Signature(dto.getWitness2Signature());
        if (dto.getEmployerReferenceNumber() != null) existing.setEmployerReferenceNumber(dto.getEmployerReferenceNumber());
        if (dto.getDate() != null) existing.setDate(dto.getDate());
        if (dto.getEmployeeAcknowledgedDate() != null) existing.setEmployeeAcknowledgedDate(dto.getEmployeeAcknowledgedDate());
        if (dto.getEmployeeSignature() != null) existing.setEmployeeSignature(dto.getEmployeeSignature());
        existing.setEmployeeReference(dto.isEmployeeReference());
        if (dto.getReferenceNo() != null) existing.setReferenceNo(dto.getReferenceNo());
        PaymentGratuityFormEntity updated = paymentGratuityFormRepository.save(existing);
        return PaymentGratuityFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deletePaymentGratuityFormById(Long id) {

        PaymentGratuityFormEntity entity = paymentGratuityFormRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Form Not Found With ID : "+id));
        UserEntity user = entity.getUserEntity();
        if(user!=null)
        {
            user.setPaymentGratuityFormEntity(null);
        }
        entity.setUserEntity(null);
        paymentGratuityFormRepository.deleteById(id);

    }
}
