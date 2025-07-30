package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.PfFormDto;
import java.util.List;

public interface PfFormService {
    PfFormDto savePfForm(PfFormDto dto);
    PfFormDto getPfFormById(Long id);
    List<PfFormDto> getAllPfForms();
    PfFormDto updatePfForm(Long id, PfFormDto dto);
    void deletePfFormById(Long id);
}
