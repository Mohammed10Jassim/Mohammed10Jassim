package com.rkt.EmployeeOnboardingModule.controller;

import com.rkt.EmployeeOnboardingModule.dto.PfFormDto;
import com.rkt.EmployeeOnboardingModule.service.PfFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/pf-form")
@RequiredArgsConstructor
public class PfFormController {

    private final PfFormService pfFormService;

    @PostMapping
    public ResponseEntity<PfFormDto> create(@Valid @RequestBody PfFormDto dto) {
        log.info("Received PF Form POST request: {}", dto);
        return new ResponseEntity<>(pfFormService.savePfForm(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PfFormDto> getById(@PathVariable Long id) {
        log.info("Fetching PF Form by ID: {}", id);
        return ResponseEntity.ok(pfFormService.getPfFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PfFormDto> update(@PathVariable Long id, @Valid @RequestBody PfFormDto dto) {
        log.info("Updating PF Form with ID: {}, Payload: {}", id, dto);
        return ResponseEntity.ok(pfFormService.updatePfForm(id, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting PF Form with ID: {}", id);
        pfFormService.deletePfFormById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<PfFormDto>> getAll() {
        List<PfFormDto> list = pfFormService.getAllPfForms();
        return ResponseEntity.ok(list);
    }
}

