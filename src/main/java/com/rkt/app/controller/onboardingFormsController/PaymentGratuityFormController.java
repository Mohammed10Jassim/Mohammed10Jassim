package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.PaymentGratuityFormDto;
import com.rkt.app.service.onboardingFormsService.PaymentGratuityFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/payment-gratuity-form")
@RequiredArgsConstructor
@CrossOrigin("*")
public class PaymentGratuityFormController {

    private final PaymentGratuityFormService paymentGratuityFormService;

    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody PaymentGratuityFormDto dto) {
        log.info("Received Payment Gratuity Form POST request: {}", dto);
        paymentGratuityFormService.savePaymentGratuityForm(dto);
        return ResponseEntity.ok("Payment Gratuity Form submitted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentGratuityFormDto> getById(@PathVariable Long id) {
        log.info("Fetching Payment Gratuity Form by ID: {}", id);
        return ResponseEntity.ok(paymentGratuityFormService.getPaymentGratuityFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @Valid @RequestBody PaymentGratuityFormDto dto) {
        log.info("Updating Payment Gratuity Form with ID: {}, Payload: {}", id, dto);
        paymentGratuityFormService.updatePaymentGratuityForm(id, dto);
        return ResponseEntity.ok("Payment Gratuity Form updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        log.info("Deleting Payment Gratuity Form with ID: {}", id);
        paymentGratuityFormService.deletePaymentGratuityFormById(id);
        return ResponseEntity.ok("Payment Gratuity Form deleted successfully");
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping("/all")
    public ResponseEntity<List<PaymentGratuityFormDto>> getAll() {
        log.info("Fetching all the Payment Gratuity Form Details...");
        List<PaymentGratuityFormDto> list = paymentGratuityFormService.getAllPaymentGratuityForms();
        return ResponseEntity.ok(list);
    }
}
