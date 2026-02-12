package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.NominationDeclarationFormDto;
import com.rkt.app.service.onboardingFormsService.NominationDeclarationFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rkt/nomination-declaration-form")
@RequiredArgsConstructor
@CrossOrigin("*")
public class NominationDeclarationFormController {

    private final NominationDeclarationFormService nominationDeclarationFormService;

    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody NominationDeclarationFormDto dto) {
        log.info("Received Nomination Declaration Form POST request: {}", dto);
        nominationDeclarationFormService.saveForm(dto);
        return  ResponseEntity.ok("Nomination Declaration Form submitted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<NominationDeclarationFormDto> getById(@PathVariable Long id) {
        log.info("Fetching Nomination Declaration Form by ID: {}", id);
        return ResponseEntity.ok(nominationDeclarationFormService.getFormById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @Valid @RequestBody NominationDeclarationFormDto dto) {
        log.info("Updating Nomination Declaration Form with ID: {}, Payload: {}", id, dto);
        nominationDeclarationFormService.updateFormById(id,dto);
        return ResponseEntity.ok("Nomination Declaration Form updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        log.info("Deleting Nomination Declaration Form with ID: {}", id);
        nominationDeclarationFormService.deleteFormById(id);
        return ResponseEntity.ok("Nomination Declaration Form deleted successfully");
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping("/all")
    public ResponseEntity<List<NominationDeclarationFormDto>> getAll() {
        log.info("Fetching all the ND Form Details...");
        List<NominationDeclarationFormDto> list = nominationDeclarationFormService.getAllForms();
        return ResponseEntity.ok(list);
    }
}
