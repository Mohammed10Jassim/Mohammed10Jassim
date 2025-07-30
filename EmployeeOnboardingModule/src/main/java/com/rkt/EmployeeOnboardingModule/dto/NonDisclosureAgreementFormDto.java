package com.rkt.EmployeeOnboardingModule.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NonDisclosureAgreementFormDto {

    @NotNull(message = "Agreement date is required")
    private LocalDate agreementDate;

    @NotBlank(message = "Company name is required")
    @Size(max = 100, message = "Company name must not exceed 100 characters")
    private String companyName;

    @NotBlank(message = "Employee name is required")
    @Size(max = 100, message = "Employee name must not exceed 100 characters")
    private String employeeName;

    @NotNull(message = "Signed date is required")
    private LocalDate signedDate;

    @NotBlank(message = "Company signature is required")
    @Size(max = 255, message = "Company signature must not exceed 255 characters")
    private String companySignature;

    @NotBlank(message = "Employee signature is required")
    @Size(max = 255, message = "Employee signature must not exceed 255 characters")
    private String employeeSignature;

    @NotNull(message = "User ID is required")
    private Long userId;
}
