package com.rkt.app.dto.onboardingForms;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentGratuityFormDto {

    @NotBlank(message = "Establishment name and address is required")
    @Size(max = 255, message = "Establishment address must not exceed 255 characters")
    private String establishmentNameAddress;

    @NotNull(message = "Notice date is required")
    @PastOrPresent(message = "Notice date cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate noticeDate;


    @NotBlank(message = "Employee name is required")
    @Size(max = 100, message = "Employee name must not exceed 100 characters")
    private String employeeName;

    // Nominees (Optional Fields)
    @Size(max = 100, message = "Nominee name must not exceed 100 characters")
    private String nomineeName1;

    @Size(max = 100, message = "Nominee name must not exceed 100 characters")
    private String nomineeName2;

    @Size(max = 100, message = "Nominee name must not exceed 100 characters")
    private String nomineeName3;

    @Size(max = 50, message = "Nominee relation must not exceed 50 characters")
    private String nomineeRelation1;

    @Size(max = 50, message = "Nominee relation must not exceed 50 characters")
    private String nomineeRelation2;

    @Size(max = 50, message = "Nominee relation must not exceed 50 characters")
    private String nomineeRelation3;

    @Min(value = 0, message = "Nominee age cannot be negative")
    private int nomineeAge1;

    @Min(value = 0, message = "Nominee age cannot be negative")
    private int nomineeAge2;

    @Min(value = 0, message = "Nominee age cannot be negative")
    private int nomineeAge3;

    @DecimalMin(value = "0.0", inclusive = true, message = "Nominee share must be >= 0")
    @DecimalMax(value = "100.0", inclusive = true, message = "Nominee share must be <= 100")
    private double nomineeShare1;

    @DecimalMin(value = "0.0", inclusive = true, message = "Nominee share must be >= 0")
    @DecimalMax(value = "100.0", inclusive = true, message = "Nominee share must be <= 100")
    private double nomineeShare2;

    @DecimalMin(value = "0.0", inclusive = true, message = "Nominee share must be >= 0")
    @DecimalMax(value = "100.0", inclusive = true, message = "Nominee share must be <= 100")
    private double nomineeShare3;

    @NotBlank(message = "Sex is required")
    @Pattern(regexp = "^(male|female|other)$", message = "Sex must be Male, Female, or Other")
    private String sex;

    @NotBlank(message = "Religion is required")
    @Size(max = 50, message = "Religion must not exceed 50 characters")
    private String religion;

    @NotBlank(message = "Marital status is required")
    @Pattern(regexp = "^(single|married|divorced|widowed)$", message = "Invalid marital status")
    private String martialStatus;

    @NotBlank(message = "Department or branch is required")
    @Size(max = 100, message = "Department/Branch must not exceed 100 characters")
    private String departmentOrBranch;

    @NotBlank(message = "Post held with ticket number is required")
    @Size(max = 100, message = "Post held must not exceed 100 characters")
    private String postHeldWithTicketNumber;

    @NotNull(message = "Date of appointment is required")
    @PastOrPresent(message = "Date of appointment cannot be in the future")
    private LocalDate dateOfAppointment;

    @Size(max = 100, message = "Village name too long")
    private String village;

    @Size(max = 100, message = "Thana name too long")
    private String thana;

    @Size(max = 100, message = "Sub-division name too long")
    private String subDivision;

    @Size(max = 100, message = "Post office name too long")
    private String postOffice;

    @Size(max = 100, message = "District name too long")
    private String district;

    @Size(max = 100, message = "State name too long")
    private String state;

    @Size(max = 100, message = "Place name too long")
    private String place;

    @Size(max = 255, message = "Signature field too long")
    private String signature;

    @Size(max = 255, message = "Witness name and address 1 too long")
    private String witnessNameAndAddress1;

    @Size(max = 255, message = "Witness name and address 2 too long")
    private String witnessNameAndAddress2;

    @Size(max = 100, message = "Witness signature 1 too long")
    private String witness1Signature;

    @Size(max = 100, message = "Witness signature 2 too long")
    private String witness2Signature;

    @Size(max = 100, message = "Employer reference number too long")
    private String employerReferenceNumber;

    @PastOrPresent(message = "Date cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;


    @PastOrPresent(message = "Acknowledged date cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate employeeAcknowledgedDate;

    @Size(max = 100, message = "Employee signature too long")
    private String employeeSignature;

    private boolean isEmployeeReference;

    @Size(max = 100, message = "Reference number must not exceed 100 characters")
    private String referenceNo;

    @AssertTrue(message = "Reference number is required when employee reference is true")
    public boolean isReferenceValid() {
        return !isEmployeeReference || (referenceNo != null && !referenceNo.trim().isEmpty());
    }
}

