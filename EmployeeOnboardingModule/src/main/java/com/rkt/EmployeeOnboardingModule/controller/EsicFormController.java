package com.rkt.EmployeeOnboardingModule.controller;

import com.rkt.EmployeeOnboardingModule.dto.EsicFormDto;
import com.rkt.EmployeeOnboardingModule.repository.EsicFormRepository;
import com.rkt.EmployeeOnboardingModule.service.EsicFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/rkt/esic-form")
@RequiredArgsConstructor
public class EsicFormController {
    private final EsicFormRepository esicFormRepository;

    private final EsicFormService esicFormService;

    @PostMapping
    public ResponseEntity<EsicFormDto> create(@Valid @RequestBody EsicFormDto dto) {
        log.info("Received ESIC Form POST request: {}", dto);
        return new ResponseEntity<>(esicFormService.saveEsicForm(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EsicFormDto> getById(@PathVariable Long id) {
        log.info("Fetching ESIC Form by ID: {}", id);
        return ResponseEntity.ok(esicFormService.getEsicFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EsicFormDto> update(@PathVariable Long id, @Valid @RequestBody EsicFormDto dto) {
        log.info("Updating ESIC Form with ID: {}, Payload: {}", id, dto);
        return ResponseEntity.ok(esicFormService.updateEsicForm(id, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting ESIC Form with ID: {}", id);
        esicFormService.deleteFormById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<EsicFormDto>> getAllEsicForms() {
        List<EsicFormDto> list = esicFormService.getAllEsicForms();
        return ResponseEntity.ok(list);
    }

}
