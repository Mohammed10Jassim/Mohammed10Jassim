package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.PaymentGratuityFormDto;
import java.util.List;

public interface PaymentGratuityFormService {
    PaymentGratuityFormDto savePaymentGratuityForm(PaymentGratuityFormDto dto);
    PaymentGratuityFormDto getPaymentGratuityFormById(Long id);
    List<PaymentGratuityFormDto> getAllPaymentGratuityForms();
    PaymentGratuityFormDto updatePaymentGratuityForm(Long id, PaymentGratuityFormDto dto);
    void deletePaymentGratuityFormById(Long id);
}
