package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.PfFormDto;
import com.rkt.app.service.onboardingFormsService.PfFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/pf-form")
@RequiredArgsConstructor
@CrossOrigin("*") // Allow all origins for development; adjust for production
public class PfFormController {

    private final PfFormService pfFormService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody PfFormDto dto) {
        log.info("Received PF Form POST request: {}", dto);
        pfFormService.savePfForm(dto);
        return ResponseEntity.ok("Pf Form submitted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        log.info("Fetching PF Form by ID: {}", id);
        return ResponseEntity.ok(pfFormService.getPfFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody PfFormDto dto) {
        log.info("Updating PF Form with ID: {}, Payload: {}", id, dto);
        pfFormService.updatePfForm(id, dto);
        return ResponseEntity.ok("Pf Form updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        log.info("Deleting PF Form with ID: {}", id);
        pfFormService.deletePfFormById(id);
        return ResponseEntity.ok("Pf Form deleted successfully");
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        log.info("Fetching all the Pf Form Details...");
        List<PfFormDto> list = pfFormService.getAllPfForms();
        return ResponseEntity.ok(list);
    }
}