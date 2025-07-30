package com.rkt.EmployeeOnboardingModule.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.util.Date;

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
    private Date dob;

    @NotBlank(message = "Marital status is required")
    @Pattern(regexp = "^(Single|Married|Divorced|Widowed)$", message = "Invalid marital status")
    private String maritalStatus;

    @NotBlank(message = "Sex is required")
    @Pattern(regexp = "^(Male|Female|Other)$", message = "Sex must be Male, Female, or Other")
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

    // Section B – Employer’s particulars
    @NotNull(message = "Date of appointment is required")
    private Date dateOfAppointment;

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
    private Date dobOfFamilyParticular1;
    private String relationOfFamilyParticular1;
    private boolean residingWithHim1;
    private String townOfFamilyParticular1;
    private String stateOfFamilyParticular1;

    private String nameOfFamilyParticular2;
    private Date dobOfFamilyParticular2;
    private String relationOfFamilyParticular2;
    private boolean residingWithHim2;
    private String townOfFamilyParticular2;
    private String stateOfFamilyParticular2;

    private String nameOfFamilyParticular3;
    private Date dobOfFamilyParticular3;
    private String relationOfFamilyParticular3;
    private boolean residingWithHim3;
    private String townOfFamilyParticular3;
    private String stateOfFamilyParticular3;

    private String nameOfFamilyParticular4;
    private Date dobOfFamilyParticular4;
    private String relationOfFamilyParticular4;
    private boolean residingWithHim4;
    private String townOfFamilyParticular4;
    private String stateOfFamilyParticular4;

    private String nameOfFamilyParticular5;
    private Date dobOfFamilyParticular5;
    private String relationOfFamilyParticular5;
    private boolean residingWithHim5;
    private String townOfFamilyParticular5;
    private String stateOfFamilyParticular5;

    @NotNull(message = "User ID is required")
    private Long userId;
}
