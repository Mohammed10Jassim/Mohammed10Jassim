package com.rkt.app.service.onboardingFormsService;

import com.rkt.app.dto.onboardingForms.PfFormDto;

import java.util.List;

public interface PfFormService {

    PfFormDto savePfForm(PfFormDto dto);

    PfFormDto getPfFormById(Long id);

    List<PfFormDto> getAllPfForms();

    PfFormDto updatePfForm(Long id, PfFormDto dto);

    void deletePfFormById(Long id);
}

