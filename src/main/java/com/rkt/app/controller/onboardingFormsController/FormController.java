package com.rkt.app.controller.onboardingFormsController;

import com.rkt.app.dto.responseDto.onboardingForm.AdminUserOnboardingFormStatusDto;
import com.rkt.app.dto.responseDto.user.UserFormStatusResponseDto;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/form-status")
@CrossOrigin("*")
public class FormController {

    private final UserService userService;
    private final UserOnboardingStatusService userOnboardingStatusService;

    @GetMapping
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    public ResponseEntity<List<UserFormStatusResponseDto>> getUsersByFormStatus(@RequestParam(required = false) Boolean formFilled)
    {
        log.info("fetching list of all the users by formStatus");
        return ResponseEntity.ok(userService.getUsersByFormFilled(formFilled));
    }
    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    public Page<AdminUserOnboardingFormStatusDto> getAllUsersOnboardingStatus(@RequestParam(required = false) Integer page, @RequestParam(required = false) Integer size)
    {
        Pageable pageable;

        if (page == null || size == null)
        {
            pageable = Pageable.unpaged();
        }
        else
        {
            pageable = PageRequest.of(page, size);
        }

        return userOnboardingStatusService.getAllUsersOnboardingStatus(pageable);
    }




}
