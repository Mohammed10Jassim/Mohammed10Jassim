package com.rkt.app.dto.onboardingForms;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rkt.app.entity.UserEntity;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PfFormDto {

    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must be at most 50 characters")
    private String name;

    @NotNull(message = "Date of Birth is required")
    @Past(message = "Date of Birth must be in the past")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;


    @NotBlank(message = "Father/Husband name is required")
    @Size(max = 50, message = "Name must be at most 50 characters")
    private String fhName;

    @NotBlank(message = "Relationship is required")
    @Size(max = 30, message = "Relationship must not exceed 30 characters")
    private String relationship;

    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(male|female|other)$", message = "Gender must be Male, Female, or Other")
    private String gender;

    @NotBlank(message = "Mobile is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit mobile number")
    private String mobile;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    private boolean earlierPfMember;

    private boolean earlierPensionMember;

    @Pattern(regexp = "^[0-9]{1,12}$", message = "UAN must be numeric and up to 12 digits")
    private String uan;


    @PastOrPresent(message = "Date of exit cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfExit;

    @Digits(integer = 12, fraction = 0, message = "Scheme Certificate Number must be up to 12 digits")
    private long schemeCertificateNumber;

    @Digits(integer = 12, fraction = 0, message = "PPO Number must be up to 12 digits")
    private long ppoNumber;

    private boolean internationalWorker;

    @Size(max = 50, message = "Country name should not exceed 50 characters")
    private String countryOfOrigin;

    @NotBlank(message = "Educational qualification is required")
    @Size(max = 100, message = "Educational qualification must not exceed 100 characters")
    private String educationalQualification;

    @NotBlank(message = "Marital status is required")
    @Pattern(regexp = "^(single|married|divorced|widowed)$", message = "Invalid marital status")
    private String maritalStatus;

    private boolean speciallyAble;

    @Size(max = 100, message = "Special ability category must not exceed 100 characters")
    private String speciallyAbleCategory;

    // Bank Details
    @Size(max = 100, message = "Bank name must not exceed 100 characters")
    private String bankName;
    @Pattern(
            regexp = "^[0-9]{9,20}$",
            message = "Bank account number must be numeric and 9 to 20 digits long"
    )
    private String bankNumber;


    @Size(max = 255, message = "Bank remarks must not exceed 255 characters")
    private String bankRemarks;

    // Aadhar Details
    @Size(max = 100, message = "Aadhar name must not exceed 100 characters")
    private String aadharName;

    @Pattern(
            regexp = "^[0-9]{12}$",
            message = "Aadhaar number must be exactly 12 digits"
    )
    private String aadharNumber;


    @Size(max = 255, message = "Aadhar remarks must not exceed 255 characters")
    private String aadharRemarks;

    // PAN Details
    @Size(max = 100, message = "PAN name must not exceed 100 characters")
    private String panName;
    @Pattern(
            regexp = "^[A-Z]{5}[0-9]{4}[A-Z]$",
            message = "PAN number must be in the format: 5 capital letters, 4 digits, followed by 1 capital letter (e.g., ABCDE1234F)"
    )
    private String panNumber;


    @Size(max = 255, message = "PAN remarks must not exceed 255 characters")
    private String panRemarks;

    //@Pattern(regexp = "^[A-Z][0-9]{7}$", message = "Passport number must start with a capital letter followed by 7 digits (e.g., A1234567)")
    private String passportNumber;
    private Date passportValidFrom;
    private Date passportValidTo;
    // Passport Details
    //@Size(max = 100, message = "Passport name must not exceed 100 characters")
    private String passportName;

//    //@Pattern(regexp = "^[A-Z][0-9]{7}$", message = "Passport number must start with a capital letter followed by 7 digits (e.g., A1234567)")
//    private String passportNumber2;

   // @Size(max = 255, message = "Passport remarks must not exceed 255 characters")
    private String passportRemarks;

    // Driving License Details
    @Size(max = 100, message = "Driving license name must not exceed 100 characters")
    private String drivingLicenceName;

    @Pattern(
            regexp = "^[A-Z]{2}[0-9]{2}[0-9]{4}[0-9]{6,7}$",
            message = "Driving license number must be in format like MH1220110012345"
    )
    private String drivingLicenceNumber;


    @Size(max = 255, message = "Driving license remarks must not exceed 255 characters")
    private String drivingLicenceRemarks;

    // ESIC Card Details
    @Size(max = 100, message = "ESIC card name must not exceed 100 characters")
    private String esicCardName;

    @Size(max = 20, message = "ESIC card number must not exceed 20 characters")
    private String esicCardNumber;

    @Size(max = 255, message = "ESIC card remarks must not exceed 255 characters")
    private String esicCardRemarks;

//    @AssertTrue(message = "Passport details are mandatory for international workers")
//    public boolean isPassportValidForInternationalWorker() {
//
//        if (!internationalWorker) {
//            return true; // Passport details are optional
//        }
//
//        return passportNumber != null
//                && passportValidFrom != null
//                && passportValidTo != null
//                && countryOfOrigin != null;
//    }

}
