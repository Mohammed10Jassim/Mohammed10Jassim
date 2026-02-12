package com.rkt.app.dto.onboardingForms;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NonDisclosureAgreementFormDto {

    @NotNull(message = "Agreement date is required")
    @PastOrPresent(message = "Agreement date cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate agreementDate;

    @NotBlank(message = "Company name is required")
    @Size(max = 100, message = "Company name must not exceed 100 characters")
    private String companyName;

    @NotBlank(message = "Company address is required")
    @Size(max = 255, message = "Company address must not exceed 255 characters")
    private String companyAddress;

    @NotBlank(message = "Employee name is required")
    @Size(max = 100, message = "Employee name must not exceed 100 characters")
    private String employeeName;

    @NotNull(message = "Signed date is required")
    @PastOrPresent(message = "Signed date cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate signedDate;

    @NotBlank(message = "Company signature is required")
    @Size(max = 255, message = "Company signature must not exceed 255 characters")
    private String companySignature;

    @NotBlank(message = "Employee signature is required")
    @Size(max = 255, message = "Employee signature must not exceed 255 characters")
    private String employeeSignature;

}

