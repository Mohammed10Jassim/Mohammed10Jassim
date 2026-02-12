package com.rkt.app.service.onboardingFormsService;

import com.rkt.app.dto.onboardingForms.PaymentGratuityFormDto;

import java.util.List;

public interface PaymentGratuityFormService {

    PaymentGratuityFormDto savePaymentGratuityForm(PaymentGratuityFormDto dto);

    PaymentGratuityFormDto getPaymentGratuityFormById(Long id);

    List<PaymentGratuityFormDto> getAllPaymentGratuityForms();

    PaymentGratuityFormDto updatePaymentGratuityForm(Long id, PaymentGratuityFormDto dto);

    void deletePaymentGratuityFormById(Long id);
}
