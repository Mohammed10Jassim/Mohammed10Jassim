package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.NominationDeclarationFormDto;

import java.util.List;

public interface NominationDeclarationFormService {

    NominationDeclarationFormDto saveForm(NominationDeclarationFormDto nominationDeclarationFormDto);
    NominationDeclarationFormDto getFormById(Long id);
    List<NominationDeclarationFormDto> getAllForms();
    NominationDeclarationFormDto updateFormById(Long id,NominationDeclarationFormDto nominationDeclarationFormDto);
    void deleteFormById(Long id);

}
