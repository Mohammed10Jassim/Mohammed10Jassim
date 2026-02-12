package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.NonDisclosureAgreementFormDto;
import com.rkt.app.service.onboardingFormsService.NonDisclosureAgreementFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/rkt/non-disclosure-agreement-form")
@CrossOrigin("*")
public class NonDisclosureAgreementFormController {

    private final NonDisclosureAgreementFormService nonDisclosureAgreementFormService;

    @PostMapping
    public ResponseEntity<String> saveForm(@Valid @RequestBody NonDisclosureAgreementFormDto dto)
    {
        log.info("Received NDA Form POST request: {}", dto);
        nonDisclosureAgreementFormService.saveNonDisclosureAgreementForm(dto);
        return ResponseEntity.ok("NDA Form submitted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<NonDisclosureAgreementFormDto> getFormById(@PathVariable Long id)
    {
        log.info("Fetching NDA Form by ID: {}", id);
        return new ResponseEntity<>(nonDisclosureAgreementFormService.getNonDisclosureAgreementFormById(id), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping("/all")
    public ResponseEntity<List<NonDisclosureAgreementFormDto>> getAllForms()
    {
        log.info("Fetching all the NDA Form Details...");
        return new ResponseEntity<>(nonDisclosureAgreementFormService.getAllNonDisclosureAgreementForms(),HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateForm(@PathVariable Long id,@Valid @RequestBody NonDisclosureAgreementFormDto dto)
    {
        nonDisclosureAgreementFormService.updateNonDisclosureAgreementForm(id,dto);
        return ResponseEntity.ok("NDA Form updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteForm(@PathVariable Long id)
    {
        log.info("Deleting NDA Form with ID: {}", id);
        nonDisclosureAgreementFormService.deleteNonDisclosureAgreementFormById(id);
        return ResponseEntity.ok("NDA Form deleted successfully");
    }

}
