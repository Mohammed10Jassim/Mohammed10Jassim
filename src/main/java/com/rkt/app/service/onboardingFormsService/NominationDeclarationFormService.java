package com.rkt.app.service.onboardingFormsService;

import com.rkt.app.dto.onboardingForms.NominationDeclarationFormDto;

import java.util.List;

public interface NominationDeclarationFormService {

    NominationDeclarationFormDto saveForm(NominationDeclarationFormDto nominationDeclarationFormDto);

    NominationDeclarationFormDto getFormById(Long id);

    List<NominationDeclarationFormDto> getAllForms();

    NominationDeclarationFormDto updateFormById(Long id,NominationDeclarationFormDto nominationDeclarationFormDto);

    void deleteFormById(Long id);

}
