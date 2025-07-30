package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.RevisedFormDto;
import java.util.List;

public interface RevisedFormService {
    RevisedFormDto saveRevisedForm(RevisedFormDto dto);
    RevisedFormDto getRevisedFormById(Long id);
    List<RevisedFormDto> getAllRevisedForms();
    RevisedFormDto updateRevisedForm(Long id, RevisedFormDto dto);
    void deleteRevisedFormById(Long id);
}
