package com.rkt.EmployeeOnboardingModule.controller;

import com.rkt.EmployeeOnboardingModule.dto.NonDisclosureAgreementFormDto;
import com.rkt.EmployeeOnboardingModule.service.NonDisclosureAgreementFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/rkt/non-disclosure-agreement-form")
public class NonDisclosureAgreementFormController {

    private final NonDisclosureAgreementFormService nonDisclosureAgreementFormService;

    @PostMapping
    public ResponseEntity<NonDisclosureAgreementFormDto> saveForm(@Valid @RequestBody NonDisclosureAgreementFormDto dto)
    {
        log.info("Received NDA Form POST request: {}", dto);
       return new ResponseEntity<>(nonDisclosureAgreementFormService.saveNonDisclosureAgreementForm(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NonDisclosureAgreementFormDto> getFormById(@PathVariable Long id)
    {
        log.info("Fetching NDA Form by ID: {}", id);
        return new ResponseEntity<>(nonDisclosureAgreementFormService.getNonDisclosureAgreementFormById(id),HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<NonDisclosureAgreementFormDto>> getAllForms()
    {
        return new ResponseEntity<>(nonDisclosureAgreementFormService.getAllNonDisclosureAgreementForms(),HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<NonDisclosureAgreementFormDto> updateForm(@PathVariable Long id,@Valid @RequestBody NonDisclosureAgreementFormDto dto)
    {
        return new ResponseEntity<>(nonDisclosureAgreementFormService.updateNonDisclosureAgreementForm(id,dto),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteForm(@PathVariable Long id)
    {
        log.info("Deleting NDA Form with ID: {}", id);
        nonDisclosureAgreementFormService.deleteNonDisclosureAgreementFormById(id);
        return ResponseEntity.noContent().build();
    }

}
