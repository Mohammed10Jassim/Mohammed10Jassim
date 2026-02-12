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
public class EsicFormDto {

    // Section A – Insured Person's particulars
    @NotBlank(message = "Insurance number is required")
    private String insuranceNo;

    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    private String name;

    @NotBlank(message = "Father/Husband Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    private String fhName;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be a past date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;


    @NotBlank(message = "Marital status is required")
    @Pattern(regexp = "^(single|married|divorced|widowed)$", message = "Invalid marital status")
    private String maritalStatus;

    @NotBlank(message = "Sex is required")
    @Pattern(regexp = "^(male|female|other)$", message = "Sex must be Male, Female, or Other")
    private String sex;

    @NotBlank(message = "Present address is required")
    @Size(max = 255, message = "Address is too long")
    private String preAddress;

    @NotNull(message = "Present pin code is required")
    @Digits(integer = 6, fraction = 0, message = "Pincode must be 6 digits")
    private Long prePin;

    @Email(message = "Enter a valid present email")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    private String preEmail;

    @NotBlank(message = "Permanent address is required")
    @Size(max = 255, message = "Address is too long")
    private String perAddress;

    @NotNull(message = "Permanent pin code is required")
    @Digits(integer = 6, fraction = 0, message = "Pincode must be 6 digits")
    private Long perPin;

    @Email(message = "Enter a valid permanent email")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    private String perEmail;

    @NotBlank(message = "Branch office is required")
    private String branchOffice;

    @NotBlank(message = "Dispensary is required")
    private String dispensary;

    @NotNull(message = "Date of appointment is required")
    @PastOrPresent(message = "Date of appointment cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfAppointment;


    @NotBlank(message = "Name and address is required")
    @Size(max = 255, message = "Address is too long")
    private String nameAddress;

    private String preInsuranceNo;
    private Long preEmployerCode;
    private String preNameAddress;

    // Section C – Nominee details
    @Size(max = 50, message = "Nominee name is too long")
    private String nameOfNominee;

    @Size(max = 30, message = "Relationship should not exceed 30 characters")
    private String relationWithInsured;

    @Size(max = 255, message = "Address is too long")
    private String address;

    // Section D – Family Particulars
    private String nameOfFamilyParticular1;
    @PastOrPresent(message = "Date of birth must be in the past or today")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dobOfFamilyParticular1;
    private String relationOfFamilyParticular1;
    private boolean residingWithHim1;
    private String townOfFamilyParticular1;
    private String stateOfFamilyParticular1;

    private String nameOfFamilyParticular2;
    @PastOrPresent(message = "Date of birth must be in the past or today")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dobOfFamilyParticular2;
    private String relationOfFamilyParticular2;
    private boolean residingWithHim2;
    private String townOfFamilyParticular2;
    private String stateOfFamilyParticular2;

    private String nameOfFamilyParticular3;
    @PastOrPresent(message = "Date of birth must be in the past or today")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dobOfFamilyParticular3;
    private String relationOfFamilyParticular3;
    private boolean residingWithHim3;
    private String townOfFamilyParticular3;
    private String stateOfFamilyParticular3;

    private String nameOfFamilyParticular4;
    @PastOrPresent(message = "Date of birth must be in the past or today")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dobOfFamilyParticular4;
    private String relationOfFamilyParticular4;
    private boolean residingWithHim4;
    private String townOfFamilyParticular4;
    private String stateOfFamilyParticular4;

    private String nameOfFamilyParticular5;
    @PastOrPresent(message = "Date of birth must be in the past or today")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dobOfFamilyParticular5;
    private String relationOfFamilyParticular5;
    private boolean residingWithHim5;
    private String townOfFamilyParticular5;
    private String stateOfFamilyParticular5;

}

