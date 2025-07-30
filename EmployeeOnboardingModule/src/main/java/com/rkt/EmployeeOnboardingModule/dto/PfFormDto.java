package com.rkt.EmployeeOnboardingModule.dto;

import jakarta.validation.constraints.*;
import lombok.*;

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
    private Date dob;

    @NotBlank(message = "Father/Husband name is required")
    @Size(max = 50, message = "Name must be at most 50 characters")
    private String fhName;

    @NotBlank(message = "Relationship is required")
    @Size(max = 30, message = "Relationship must not exceed 30 characters")
    private String relationship;

    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be Male, Female, or Other")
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

    @Digits(integer = 12, fraction = 0, message = "UAN must be up to 12 digits")
    private long uan;

    private Date dateOfExit;

    @Digits(integer = 12, fraction = 0, message = "Scheme Certificate Number must be up to 12 digits")
    private long schemeCertificateNumber;

    @Digits(integer = 12, fraction = 0, message = "PPO Number must be up to 12 digits")
    private long ppoNumber;

    private boolean internationalWorker;

    @Size(max = 50, message = "Country name should not exceed 50 characters")
    private String countryOfOrigin;

    @Digits(integer = 10, fraction = 0, message = "Passport number must be numeric")
    private long passportNumber;

    private Date passportValidFrom;
    private Date passportValidTo;

    @NotBlank(message = "Educational qualification is required")
    @Size(max = 100, message = "Educational qualification must not exceed 100 characters")
    private String educationalQualification;

    @NotBlank(message = "Marital status is required")
    @Pattern(regexp = "^(Single|Married|Divorced|Widowed)$", message = "Invalid marital status")
    private String maritalStatus;

    private boolean speciallyAble;

    @Size(max = 100, message = "Special ability category must not exceed 100 characters")
    private String speciallyAbleCategory;

    // Bank Details
    @Size(max = 100, message = "Bank name must not exceed 100 characters")
    private String bankName;

    @Digits(integer = 20, fraction = 0, message = "Bank account number must be numeric")
    private long bankNumber;

    @Size(max = 255, message = "Bank remarks must not exceed 255 characters")
    private String bankRemarks;

    // Aadhar Details
    @Size(max = 100, message = "Aadhar name must not exceed 100 characters")
    private String aadharName;

    @Digits(integer = 12, fraction = 0, message = "Aadhar number must be 12 digits")
    private long aadharNumber;

    @Size(max = 255, message = "Aadhar remarks must not exceed 255 characters")
    private String aadharRemarks;

    // PAN Details
    @Size(max = 100, message = "PAN name must not exceed 100 characters")
    private String panName;

    @Size(max = 10, message = "PAN number must be 10 characters")
    private String panNumber;

    @Size(max = 255, message = "PAN remarks must not exceed 255 characters")
    private String panRemarks;

    // Passport Details
    @Size(max = 100, message = "Passport name must not exceed 100 characters")
    private String passportName;

    @Size(max = 15, message = "Passport number must not exceed 15 characters")
    private String passportNumber2;

    @Size(max = 255, message = "Passport remarks must not exceed 255 characters")
    private String passportRemarks;

    // Driving License Details
    @Size(max = 100, message = "Driving license name must not exceed 100 characters")
    private String drivingLicenceName;

    @Size(max = 20, message = "Driving license number must not exceed 20 characters")
    private String drivingLicenceNumber;

    @Size(max = 255, message = "Driving license remarks must not exceed 255 characters")
    private String drivingLicenceRemarks;

    // Election Card Details
    @Size(max = 100, message = "Election card name must not exceed 100 characters")
    private String electionCardName;

    @Size(max = 20, message = "Election card number must not exceed 20 characters")
    private String electionCardNumber;

    @Size(max = 255, message = "Election card remarks must not exceed 255 characters")
    private String electionCardRemarks;

    // Ration Card Details
    @Size(max = 100, message = "Ration card name must not exceed 100 characters")
    private String rationCardName;

    @Size(max = 20, message = "Ration card number must not exceed 20 characters")
    private String rationCardNumber;

    @Size(max = 255, message = "Ration card remarks must not exceed 255 characters")
    private String rationCardRemarks;

    // ESIC Card Details
    @Size(max = 100, message = "ESIC card name must not exceed 100 characters")
    private String esicCardName;

    @Size(max = 20, message = "ESIC card number must not exceed 20 characters")
    private String esicCardNumber;

    @Size(max = 255, message = "ESIC card remarks must not exceed 255 characters")
    private String esicCardRemarks;

    @NotNull(message = "User ID is required")
    private Long userId;
}
