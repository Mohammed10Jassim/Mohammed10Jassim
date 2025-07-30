package com.rkt.EmployeeOnboardingModule.controller;

import com.rkt.EmployeeOnboardingModule.dto.RevisedFormDto;
import com.rkt.EmployeeOnboardingModule.service.RevisedFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/revised-form")
@RequiredArgsConstructor
public class RevisedFormController {

    private final RevisedFormService revisedFormService;

    @PostMapping
    public ResponseEntity<RevisedFormDto> create(@Valid @RequestBody RevisedFormDto dto) {
        log.info("Received Revised Form POST request: {}", dto);
        return new ResponseEntity<>(revisedFormService.saveRevisedForm(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RevisedFormDto> getById(@PathVariable Long id) {
        log.info("Fetching Revised Form by ID: {}", id);
        return ResponseEntity.ok(revisedFormService.getRevisedFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<RevisedFormDto> update(@PathVariable Long id, @Valid @RequestBody RevisedFormDto dto) {
        log.info("Updating Revised Form with ID: {}, Payload: {}", id, dto);
        return ResponseEntity.ok(revisedFormService.updateRevisedForm(id, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting Revised Form with ID: {}", id);
        revisedFormService.deleteRevisedFormById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<RevisedFormDto>> getAll() {
        List<RevisedFormDto> list = revisedFormService.getAllRevisedForms();
        return ResponseEntity.ok(list);
    }
}
