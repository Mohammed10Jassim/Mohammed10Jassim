package com.rkt.app.service.onboardingFormsService;

import com.rkt.app.dto.onboardingForms.JoiningFormDto;

import java.util.List;

public interface JoinFormService {

    JoiningFormDto saveJoiningForm(JoiningFormDto joiningFormDto);

    List<JoiningFormDto> getAllJoiningForms();

    JoiningFormDto getJoiningFormById(Long id);

    JoiningFormDto updateJoiningFormById(Long id,JoiningFormDto joiningFormDto);

    void deleteJoiningFormById(Long id);
}
