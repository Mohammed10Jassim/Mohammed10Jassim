package com.rkt.app.dto.onboardingForms;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RevisedFormDto {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;

    @NotBlank(message = "Father/Husband Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String fatherHusbandName;

    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Sex is required")
    @Pattern(regexp = "^(male|female|other)$", message = "Sex must be Male, Female, or Other")
    private String sex;

    @NotBlank(message = "Marital status is required")
    @Pattern(regexp = "^(single|married|divorced|widowed)$", message = "Invalid marital status")
    private String martialStatus;

    @NotNull(message = "Account number is required")
    @Digits(integer = 20, fraction = 0, message = "Account number must be numeric and up to 20 digits")
    private Long accountNumber;

    @NotBlank(message = "Permanent address is required")
    @Size(max = 255, message = "Address must not exceed 255 characters")
    private String permanentAddress;

    @Size(max = 255, message = "Temporary address must not exceed 255 characters")
    private String temporaryAddress;

    // Nominee
    @Size(max = 100, message = "Nominee name must not exceed 100 characters")
    @NotBlank(message = "Nominee name is required")
    private String nomineeName;

    @Size(max = 255, message = "Nominee address must not exceed 255 characters")
    @NotBlank(message = "Nominee address is required")
    private String nomineeAddress;

    @Size(max = 50, message = "Nominee relation must not exceed 50 characters")
    @NotBlank(message = "Nominee relation is required")
    private String nomineeRelation;

    private LocalDate nomineeDateOfBirth;

    @DecimalMin(value = "0.0", message = "Share must be at least 0%")
    @DecimalMax(value = "100.0", message = "Share cannot exceed 100%")
    @NotNull(message = "Nominee share is required")
    private Double nomineeShare;


    private boolean isNomineeMinor;

    @Size(max = 255, message = "Guardian info must not exceed 255 characters")
    private String nomineeGuardianNameRelationAddress;

    // Family members (optional but validated if present)
    @Size(max = 100)
    private String familyMember1;
    @Size(max = 100)
    private String familyMember2;
    @Size(max = 100)
    private String familyMember3;
    @Size(max = 100)
    private String familyMember4;

    @Size(max = 255)
    private String addrress1;
    @Size(max = 255)
    private String addrress2;
    @Size(max = 255)
    private String addrress3;
    @Size(max = 255)
    private String addrress4;

    private LocalDate dateOfBirth1;
    private LocalDate dateOfBirth2;
    private LocalDate dateOfBirth3;
    private LocalDate dateOfBirth4;

    @Size(max = 50)
    private String relation1;
    @Size(max = 50)
    private String relation2;
    @Size(max = 50)
    private String relation3;
    @Size(max = 50)
    private String relation4;

    @Size(max = 255)
    private String widowPensionNomineeNameAndAddress1;
    @Size(max = 255)
    private String widowPensionNomineeNameAndAddress2;
    @Size(max = 255)
    private String widowPensionNomineeNameAndAddress3;
    @Size(max = 255)
    private String widowPensionNomineeNameAndAddress4;

    private LocalDate widowPensionNomineeDateOfBirth1;
    private LocalDate widowPensionNomineeDateOfBirth2;
    private LocalDate widowPensionNomineeDateOfBirth3;
    private LocalDate widowPensionNomineeDateOfBirth4;

    @Size(max = 50)
    private String widowPensionNomineeRelation1;
    @Size(max = 50)
    private String widowPensionNomineeRelation2;
    @Size(max = 50)
    private String widowPensionNomineeRelation3;
    @Size(max = 50)
    private String widowPensionNomineeRelation4;

}
