package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.convertor.onboardingFormsConverter.PaymentGratuityFormMapper;
import com.rkt.app.dto.onboardingForms.PaymentGratuityFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.PaymentGratuityFormEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.onboardingFormsRepository.PaymentGratuityFormRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.PaymentGratuityFormService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentGratuityFormServiceImpl
        implements PaymentGratuityFormService {

    private final PaymentGratuityFormRepository paymentGratuityFormRepository;
    private final UserService userService;
    private final UserOnboardingStatusService userOnboardingStatusService;

    @Override
    @Transactional
    public PaymentGratuityFormDto savePaymentGratuityForm(
            PaymentGratuityFormDto dto
    ) {
        UserEntity user = userService.getUserByToken();

        if (paymentGratuityFormRepository.existsByUserEntity(user)) {
            throw new GeneralException(
                    "Payment Gratuity Form already submitted for this user");
        }

        PaymentGratuityFormEntity entity = PaymentGratuityFormMapper.toEntity(dto, user);

        PaymentGratuityFormEntity saved = paymentGratuityFormRepository.save(entity);

        userOnboardingStatusService.markCompleted(
                user.getId(),
                OnboardingFormKey.PAYMENT_GRATUITY
        );

        return PaymentGratuityFormMapper.toDto(saved);
    }

    @Override
    public PaymentGratuityFormDto getPaymentGratuityFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        PaymentGratuityFormEntity entity = paymentGratuityFormRepository.findById(id).orElseThrow(() -> new GeneralException("Payment Gratuity Form not found"));

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        return PaymentGratuityFormMapper.toDto(entity);
    }

    @Override
    public List<PaymentGratuityFormDto> getAllPaymentGratuityForms() {
        return paymentGratuityFormRepository.findAll()
                .stream()
                .map(PaymentGratuityFormMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PaymentGratuityFormDto updatePaymentGratuityForm(Long id, PaymentGratuityFormDto dto)
    {

        UserEntity user = userService.getUserByToken();

        PaymentGratuityFormEntity existing = paymentGratuityFormRepository.findById(id).orElseThrow(() -> new GeneralException("Payment Gratuity Form not found"));

        if (!existing.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        if (dto.getEstablishmentNameAddress() != null)
            existing.setEstablishmentNameAddress(dto.getEstablishmentNameAddress());
        if (dto.getNoticeDate() != null)
            existing.setNoticeDate(dto.getNoticeDate());
        if (dto.getEmployeeName() != null)
            existing.setEmployeeName(dto.getEmployeeName());

        if (dto.getNomineeName1() != null)
            existing.setNomineeName1(dto.getNomineeName1());
        if (dto.getNomineeName2() != null)
            existing.setNomineeName2(dto.getNomineeName2());
        if (dto.getNomineeName3() != null)
            existing.setNomineeName3(dto.getNomineeName3());

        if (dto.getNomineeRelation1() != null)
            existing.setNomineeRelation1(dto.getNomineeRelation1());
        if (dto.getNomineeRelation2() != null)
            existing.setNomineeRelation2(dto.getNomineeRelation2());
        if (dto.getNomineeRelation3() != null)
            existing.setNomineeRelation3(dto.getNomineeRelation3());

        existing.setNomineeAge1(dto.getNomineeAge1());
        existing.setNomineeAge2(dto.getNomineeAge2());
        existing.setNomineeAge3(dto.getNomineeAge3());

        existing.setNomineeShare1(dto.getNomineeShare1());
        existing.setNomineeShare2(dto.getNomineeShare2());
        existing.setNomineeShare3(dto.getNomineeShare3());

        if (dto.getSex() != null)
            existing.setSex(dto.getSex());
        if (dto.getReligion() != null)
            existing.setReligion(dto.getReligion());
        if (dto.getMartialStatus() != null)
            existing.setMartialStatus(dto.getMartialStatus());

        if (dto.getDepartmentOrBranch() != null)
            existing.setDepartmentOrBranch(dto.getDepartmentOrBranch());
        if (dto.getPostHeldWithTicketNumber() != null)
            existing.setPostHeldWithTicketNumber(dto.getPostHeldWithTicketNumber());
        if (dto.getDateOfAppointment() != null)
            existing.setDateOfAppointment(dto.getDateOfAppointment());

        if (dto.getVillage() != null) existing.setVillage(dto.getVillage());
        if (dto.getThana() != null) existing.setThana(dto.getThana());
        if (dto.getSubDivision() != null) existing.setSubDivision(dto.getSubDivision());
        if (dto.getPostOffice() != null) existing.setPostOffice(dto.getPostOffice());
        if (dto.getDistrict() != null) existing.setDistrict(dto.getDistrict());
        if (dto.getState() != null) existing.setState(dto.getState());

        if (dto.getPlace() != null) existing.setPlace(dto.getPlace());
        if (dto.getSignature() != null) existing.setSignature(dto.getSignature());

        if (dto.getWitnessNameAndAddress1() != null)
            existing.setWitnessNameAndAddress1(dto.getWitnessNameAndAddress1());
        if (dto.getWitnessNameAndAddress2() != null)
            existing.setWitnessNameAndAddress2(dto.getWitnessNameAndAddress2());
        if (dto.getWitness1Signature() != null)
            existing.setWitness1Signature(dto.getWitness1Signature());
        if (dto.getWitness2Signature() != null)
            existing.setWitness2Signature(dto.getWitness2Signature());

        if (dto.getEmployerReferenceNumber() != null)
            existing.setEmployerReferenceNumber(dto.getEmployerReferenceNumber());
        if (dto.getDate() != null)
            existing.setDate(dto.getDate());
        if (dto.getEmployeeAcknowledgedDate() != null)
            existing.setEmployeeAcknowledgedDate(dto.getEmployeeAcknowledgedDate());
        if (dto.getEmployeeSignature() != null)
            existing.setEmployeeSignature(dto.getEmployeeSignature());

        existing.setEmployeeReference(dto.isEmployeeReference());

        if (dto.getReferenceNo() != null)
            existing.setReferenceNo(dto.getReferenceNo());

        PaymentGratuityFormEntity updated =
                paymentGratuityFormRepository.save(existing);

        userOnboardingStatusService.markCompleted(
                existing.getUserEntity().getId(),
                OnboardingFormKey.PAYMENT_GRATUITY
        );

        return PaymentGratuityFormMapper.toDto(updated);
    }

    @Override
    public void deletePaymentGratuityFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        PaymentGratuityFormEntity entity =
                paymentGratuityFormRepository.findById(id)
                        .orElseThrow(() ->
                                new GeneralException(
                                        "Payment Gratuity Form not found"
                                )
                        );

        if (!entity.getUserEntity().getId().equals(user.getId())) {
            throw new GeneralException("Access denied");
        }

        entity.setUserEntity(null);

        paymentGratuityFormRepository.delete(entity);

        System.out.println("Payment Gratuity form deleted successfully....");
    }
}
