package com.rkt.app.dto.onboardingForms;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JoiningFormDto {

    @NotBlank(message = "Employee code is required")
    @Size(min=5,max=5, message = "Employee code must be <= 5 characters")
    @Pattern(
            regexp = "^[1-9][0-9]{4}$",
            message = "Employee code must be exactly 5 digits and cannot start with zero"
    )
    private String employeeCode;

    @NotBlank(message = "First name is required")
    @Size(max = 100, message = "First name must be <= 100 characters")
    @Pattern(regexp = "^[\\p{L} .'-]+$", message = "First name contains invalid characters")
    private String firstName;

    @Size(max = 100, message = "Middle name must be <= 100 characters")
    @Pattern(regexp = "^[\\p{L} .'-]*$", message = "Middle name contains invalid characters")
    private String middleName;

    @Size(max = 100, message = "Last name must be <= 100 characters")
    @Pattern(regexp = "^[\\p{L} .'-]*$", message = "Last name contains invalid characters")
    private String lastName;

    @Size(max = 150, message = "Display name must be <= 150 characters")
    private String displayName;

    @Size(max = 150, message = "Father/Husband name must be <= 150 characters")
    private String fatherHusbandName;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    @NotNull(message = "Date of joining is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfJoining;

    @NotBlank(message = "Designation is required")
    @Size(max = 100)
    private String designation;

    @NotBlank(message = "Permanent address is required")
    @Size(max = 1000)
    private String permanentAddress;

    @NotBlank(message = "Permanent city is required")
    @Size(max = 100)
    private String permanentCity;

    @NotBlank(message = "Permanent state is required")
    @Size(max = 100)
    private String permanentState;

    @NotBlank(message = "Permanent pin code is required")
    @Pattern(regexp = "^\\d{6}$", message = "Permanent pin code must be 6 digits")
    private String permanentPinCode;

    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Permanent mobile no is invalid")
    private String permanentMobileNo;

    private String correspondenceAddress;
    private String correspondenceCity;
    private String correspondenceState;

    @Pattern(regexp = "^\\d{6}$", message = "Correspondence pin code must be 6 digits")
    private String correspondencePinCode;

    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Correspondence mobile no is invalid")
    private String correspondenceMobileNo;

    // Personal contact
    @NotBlank(message = "Personal mobile is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Personal mobile must be a valid 10-digit Indian mobile number")
    private String personalMobileNo;

    @NotBlank(message = "Personal email is required")
    @Email(message = "Invalid email address")
    @Size(max = 254)
    private String personalEmail;

    // IDs
    @NotBlank(message = "PAN number is required")
    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]$", message = "PAN number is invalid")
    private String panNumber;

    @NotBlank(message = "Aadhar number is required")
    @Pattern(regexp = "^\\d{12}$", message = "Aadhar number must be 12 digits")
    private String aadharNumber;

    private boolean maritalStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate anniversaryDate;

    @Size(max = 150)
    private String spouseName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate spouseDateofBirth;

    @Size(max = 150)
    private String childName1;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate childDateOfBirth1;
    @Size(max = 50)
    private String relation1;

    @Size(max = 150)
    private String childName2;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate childDateOfBirth2;
    @Size(max = 50)
    private String relation2;

    @Size(max = 150)
    private String childName3;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate childDateOfBirth3;
    @Size(max = 50)
    private String relation3;

    @Size(max = 200)
    private String course1;
    @Size(max = 300)
    private String institution1;
    @Size(max = 200)
    private String boardOrUniversity1;
    @Pattern(regexp = "^(19|20)\\d{2}$", message = "YearOfPassing1 should be a valid year")
    private String yearOfPassing1;
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "100.0", inclusive = true)
    private Double percentage1;

    @Size(max = 200)
    private String course2;
    @Size(max = 300)
    private String institution2;
    @Size(max = 200)
    private String boardOrUniversity2;
    @Pattern(regexp = "^(19|20)\\d{2}$", message = "YearOfPassing2 should be a valid year")
    private String yearOfPassing2;
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "100.0", inclusive = true)
    private Double percentage2;

    @Size(max = 200)
    private String course3;
    @Size(max = 300)
    private String institution3;
    @Size(max = 200)
    private String boardOrUniversity3;
    @Pattern(regexp = "^(19|20)\\d{2}$", message = "YearOfPassing3 should be a valid year")
    private String yearOfPassing3;
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "100.0", inclusive = true)
    private Double percentage3;

    @Size(max = 200)
    private String course4;
    @Size(max = 300)
    private String institution4;
    @Size(max = 200)
    private String boardOrUniversity4;
    @Pattern(regexp = "^(19|20)\\d{2}$", message = "YearOfPassing4 should be a valid year")
    private String yearOfPassing4;
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "100.0", inclusive = true)
    private Double percentage4;

    @Size(max = 200)
    private String course5;
    @Size(max = 300)
    private String institution5;
    @Size(max = 200)
    private String boardOrUniversity5;
    @Pattern(regexp = "^(19|20)\\d{2}$", message = "YearOfPassing5 should be a valid year")
    private String yearOfPassing5;
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "100.0", inclusive = true)
    private Double percentage5;

    private boolean fresher;
    private boolean experienced;

    @Size(max = 300)
    private String organizationName1;
    @Size(max = 1000)
    private String organizationAddress1;
    @Pattern(regexp = "^\\d{6}$", message = "Organization pin code 1 must be 6 digits")
    private String organizationPinCode1;
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "HR mobile no 1 must be 10-digit Indian number")
    private String hrMobileNo1;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate doj1;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dol1;
    private String uanNumber1;
    private String pfNumber1;

    @Size(max = 300)
    private String organizationName2;
    @Size(max = 1000)
    private String organizationAddress2;
    @Pattern(regexp = "^\\d{6}$", message = "Organization pin code 2 must be 6 digits")
    private String organizationPinCode2;
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "HR mobile no 2 must be 10-digit Indian number")
    private String hrMobileNo2;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate doj2;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dol2;
    private String uanNumber2;
    private String pfNumber2;

    @Size(max = 100)
    private String nationality;

    @Size(max = 100)
    private String religion;

    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Emergency contact number is invalid")
    private String emergencyContactNumber;

    @Size(max = 150)
    private String emergencyContactName;

    @Size(max = 10)
    private String bloodGroup;

    @Size(max = 200)
    private String bankName;

    @Size(max = 200)
    private String branch;

    @Pattern(regexp = "^[A-Z]{4}0[A-Z0-9]{6}$", message = "IFSC code is invalid")
    private String ifscCode;

    @Pattern(regexp = "^[0-9]{9,18}$", message = "Account number must be 9 to 18 digits")
    private String accountNumber;

    @Size(max = 200)
    private String beneficiaryName;

    @Size(max = 2000)
    private String relatedDetails;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;


    @Size(max = 500)
    private String hrSignature;

    @Size(max = 500)
    private String candidateSignature;



    @AssertTrue(message = "Candidate must be at least 18 years old at date of joining")
    public boolean isValidAgeAtJoining() {
        if (dateOfBirth == null || dateOfJoining == null) return true;
        int years = Period.between(dateOfBirth, dateOfJoining).getYears();
        return years >= 18;
    }

    @AssertTrue(message = "Date of joining must be after date of birth")
    public boolean isDojAfterDob() {
        if (dateOfBirth == null || dateOfJoining == null) return true;
        return !dateOfJoining.isBefore(dateOfBirth);
    }

    @AssertTrue(message = "Anniversary date required when married or anniversary must be a past date")
    public boolean isAnniversaryValidWhenMarried() {
        if (!maritalStatus) return true;
        if (anniversaryDate == null) return false;
        return !anniversaryDate.isAfter(LocalDate.now());
    }

    @AssertTrue(message = "Candidate cannot be both fresher and experienced")
    public boolean isFresherExperienceConsistent() {
        return !(fresher && experienced);
    }


    @AssertTrue(message = "For previous employer 1, DOJ must be before DOL")
    public boolean isPreviousEmployer1DatesValid() {
        if (doj1 == null || dol1 == null) return true;
        return !doj1.isAfter(dol1);
    }

    @AssertTrue(message = "For previous employer 2, DOJ must be before DOL")
    public boolean isPreviousEmployer2DatesValid() {
        if (doj2 == null || dol2 == null) return true;
        return !doj2.isAfter(dol2);
    }


    @AssertTrue(message = "Candidate signature is required")
    public boolean isCandidateSignaturePresent() {
        return Objects.nonNull(candidateSignature) && !candidateSignature.isBlank();
    }
}

