package com.rkt.app.service.onboardingFormsService;

import com.rkt.app.dto.onboardingForms.EsicFormDto;

import java.util.List;

public interface EsicFormService {

    EsicFormDto saveEsicForm(EsicFormDto esicFormDto);

    EsicFormDto getEsicFormById(Long id);

    List<EsicFormDto> getAllEsicForms();

    EsicFormDto updateEsicForm(Long id, EsicFormDto esicFormDto);

    void deleteFormById(Long id);

}
