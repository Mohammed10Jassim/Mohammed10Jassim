package com.rkt.EmployeeOnboardingModule.controller;

import com.rkt.EmployeeOnboardingModule.dto.PaymentGratuityFormDto;
import com.rkt.EmployeeOnboardingModule.service.PaymentGratuityFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/payment-gratuity-form")
@RequiredArgsConstructor
public class PaymentGratuityFormController {

    private final PaymentGratuityFormService paymentGratuityFormService;

    @PostMapping
    public ResponseEntity<PaymentGratuityFormDto> create(@Valid @RequestBody PaymentGratuityFormDto dto) {
        log.info("Received Payment Gratuity Form POST request: {}", dto);
        return new ResponseEntity<>(paymentGratuityFormService.savePaymentGratuityForm(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentGratuityFormDto> getById(@PathVariable Long id) {
        log.info("Fetching Payment Gratuity Form by ID: {}", id);
        return ResponseEntity.ok(paymentGratuityFormService.getPaymentGratuityFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PaymentGratuityFormDto> update(@PathVariable Long id, @Valid @RequestBody PaymentGratuityFormDto dto) {
        log.info("Updating Payment Gratuity Form with ID: {}, Payload: {}", id, dto);
        return ResponseEntity.ok(paymentGratuityFormService.updatePaymentGratuityForm(id, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting Payment Gratuity Form with ID: {}", id);
        paymentGratuityFormService.deletePaymentGratuityFormById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<PaymentGratuityFormDto>> getAll() {
        List<PaymentGratuityFormDto> list = paymentGratuityFormService.getAllPaymentGratuityForms();
        return ResponseEntity.ok(list);
    }
}
