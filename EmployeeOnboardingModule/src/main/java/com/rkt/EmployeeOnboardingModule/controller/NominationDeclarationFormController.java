package com.rkt.EmployeeOnboardingModule.controller;

import com.rkt.EmployeeOnboardingModule.dto.NominationDeclarationFormDto;
import com.rkt.EmployeeOnboardingModule.service.NominationDeclarationFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/nomination-declaration-form")
@RequiredArgsConstructor
public class NominationDeclarationFormController {

    private final NominationDeclarationFormService nominationDeclarationFormService;

    @PostMapping
    public ResponseEntity<NominationDeclarationFormDto> create(@Valid @RequestBody NominationDeclarationFormDto dto) {
        log.info("Received Nomination Declaration Form POST request: {}", dto);
        return new ResponseEntity<>(nominationDeclarationFormService.saveForm(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NominationDeclarationFormDto> getById(@PathVariable Long id) {
        log.info("Fetching Nomination Declaration Form by ID: {}", id);
        return ResponseEntity.ok(nominationDeclarationFormService.getFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<NominationDeclarationFormDto> update(@PathVariable Long id, @Valid @RequestBody NominationDeclarationFormDto dto) {
        log.info("Updating Nomination Declaration Form with ID: {}, Payload: {}", id, dto);
        return ResponseEntity.ok(nominationDeclarationFormService.updateFormById(id,dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting Nomination Declaration Form with ID: {}", id);
        nominationDeclarationFormService.deleteFormById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<NominationDeclarationFormDto>> getAll() {
        List<NominationDeclarationFormDto> list = nominationDeclarationFormService.getAllForms();
        return ResponseEntity.ok(list);
    }
}
