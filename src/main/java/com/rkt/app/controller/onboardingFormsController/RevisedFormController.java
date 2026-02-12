package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.RevisedFormDto;
import com.rkt.app.service.onboardingFormsService.RevisedFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/revised-form")
@RequiredArgsConstructor
@CrossOrigin("*")
public class RevisedFormController {

    private final RevisedFormService revisedFormService;

    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody RevisedFormDto dto) {
        log.info("Received Revised Form POST request: {}", dto);
        revisedFormService.saveRevisedForm(dto);
        return  ResponseEntity.ok("Revised Form submitted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<RevisedFormDto> getById(@PathVariable Long id) {
        log.info("Fetching Revised Form by ID: {}", id);
        return ResponseEntity.ok(revisedFormService.getRevisedFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @Valid @RequestBody RevisedFormDto dto) {
        log.info("Updating Revised Form with ID: {}, Payload: {}", id, dto);
        revisedFormService.updateRevisedForm(id, dto);
        return ResponseEntity.ok("Revised Form updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        log.info("Deleting Revised Form with ID: {}", id);
        revisedFormService.deleteRevisedFormById(id);
        return ResponseEntity.ok("Revised Form deleted successfully");
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping("/all")
    public ResponseEntity<List<RevisedFormDto>> getAll() {
        log.info("Fetching all the Revised Form Details...");
        List<RevisedFormDto> list = revisedFormService.getAllRevisedForms();
        return ResponseEntity.ok(list);
    }
}
