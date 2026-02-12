package com.rkt.app.service.onboardingFormsService;

import com.rkt.app.dto.onboardingForms.NonDisclosureAgreementFormDto;

import java.util.List;

public interface NonDisclosureAgreementFormService {

    NonDisclosureAgreementFormDto saveNonDisclosureAgreementForm(NonDisclosureAgreementFormDto dto);

    NonDisclosureAgreementFormDto getNonDisclosureAgreementFormById(Long id);

    List<NonDisclosureAgreementFormDto> getAllNonDisclosureAgreementForms();

    NonDisclosureAgreementFormDto updateNonDisclosureAgreementForm(Long id, NonDisclosureAgreementFormDto dto);

    void deleteNonDisclosureAgreementFormById(Long id);
}
