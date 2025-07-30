package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.EsicFormDto;

import java.util.List;

public interface EsicFormService {

    EsicFormDto saveEsicForm(EsicFormDto esicFormDto);

    EsicFormDto getEsicFormById(Long id);

    List<EsicFormDto> getAllEsicForms();

    EsicFormDto updateEsicForm(Long id, EsicFormDto esicFormDto);

    void deleteFormById(Long id);

}
