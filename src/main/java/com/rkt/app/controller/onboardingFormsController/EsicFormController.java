package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.EsicFormDto;
import com.rkt.app.repository.onboardingFormsRepository.EsicFormRepository;
import com.rkt.app.service.onboardingFormsService.EsicFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/esic-form")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EsicFormController {
    private final EsicFormRepository esicFormRepository;

    private final EsicFormService esicFormService;

    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody EsicFormDto dto) {
        log.info("Received ESIC Form POST request: {}", dto);
        esicFormService.saveEsicForm(dto);
        return ResponseEntity.ok(" Esic Form submitted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<EsicFormDto> getById(@PathVariable Long id) {
        log.info("Fetching ESIC Form by ID: {}", id);
        return ResponseEntity.ok(esicFormService.getEsicFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @Valid @RequestBody EsicFormDto dto) {
        log.info("Updating ESIC Form with ID: {}, Payload: {}", id, dto);
        esicFormService.updateEsicForm(id, dto);
        return ResponseEntity.ok("Esic Form updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        log.info("Deleting ESIC Form with ID: {}", id);
        esicFormService.deleteFormById(id);
        return ResponseEntity.ok("Esic Form deleted successfully");
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping("/all")
    public ResponseEntity<List<EsicFormDto>> getAllEsicForms() {
        log.info("Fetching all the ESIC Form Details...");
        List<EsicFormDto> list = esicFormService.getAllEsicForms();
        return ResponseEntity.ok(list);
    }

}
