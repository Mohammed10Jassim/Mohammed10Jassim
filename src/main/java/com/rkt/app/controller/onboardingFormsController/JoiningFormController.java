package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.onboardingForms.JoiningFormDto;
import com.rkt.app.service.onboardingFormsService.JoinFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/rkt/joining-form")
@CrossOrigin("*")
@Slf4j
@RequiredArgsConstructor
public class JoiningFormController {
    private final JoinFormService joinFormService;

    @PostMapping
    public ResponseEntity<?> saveJoiningForm(
            @Valid @RequestBody JoiningFormDto joiningFormDto,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            Map<String, String> errors = bindingResult.getFieldErrors().stream()
                    .collect(Collectors.toMap(
                            FieldError::getField,
                            FieldError::getDefaultMessage,
                            (oldVal, newVal) -> oldVal + "; " + newVal
                    ));

            List<String> global = bindingResult.getGlobalErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .toList();

            Map<String, Object> payload = new HashMap<>();
            payload.put("fieldErrors", errors);
            payload.put("globalErrors", global);

            return ResponseEntity.badRequest().body(payload);
        }
        log.info("Received ESIC Form POST request: {}", joiningFormDto);
        joinFormService.saveJoiningForm(joiningFormDto);
        return new ResponseEntity<>("Joining Form submitted successfully...", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJoiningFormById(@PathVariable Long id)
    {
        log.info("Fetching Joining Form by ID: {}", id);
        return new ResponseEntity<>(joinFormService.getJoiningFormById(id),HttpStatus.OK);
    }
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping("/all")
    public ResponseEntity<?> getAllJoiningForms()
    {
        log.info("Fetching all the Joining Form Details...");
        return new ResponseEntity<>(joinFormService.getAllJoiningForms(),HttpStatus.OK);
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<?> updateJoinigFormById(@PathVariable Long id, @RequestBody JoiningFormDto joiningFormDto)
    {
        log.info("Updating Joining Form with ID: {}, Payload: {}", id, joiningFormDto);
        joinFormService.updateJoiningFormById(id,joiningFormDto);
        return new ResponseEntity<>("Joining Form updated Successfully...",HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJoiningFormById(@PathVariable Long id)
    {
        log.info("Deleting Joining Form with ID: {}", id);
        joinFormService.deleteJoiningFormById(id);
        return new ResponseEntity<>("Joining Form Deleted Successfully...",HttpStatus.NO_CONTENT);
    }




}

