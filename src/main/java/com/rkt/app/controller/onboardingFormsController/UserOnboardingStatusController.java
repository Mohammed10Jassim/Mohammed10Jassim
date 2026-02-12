package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.OnboardingFormStatusDto;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/onboarding")
@CrossOrigin("*")
@RequiredArgsConstructor
public class UserOnboardingStatusController {

    private  final UserOnboardingStatusService userOnboardingStatusService;

    @GetMapping("/status")
    public ResponseEntity<List<OnboardingFormStatusDto>> getUserOnboardingStatus(@RequestParam(required = false) Long userId)
    {
        return ResponseEntity.ok(userOnboardingStatusService.getUserOnboardingStatus(userId));
    }





}
