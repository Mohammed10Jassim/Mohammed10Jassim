package com.rkt.EmployeeOnboardingModule.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "pfForm")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PfFormEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private Date dob;
    private String fhName;
    private String relationship;
    private String gender;
    private String mobile;
    private String email;
    private boolean earlierPfMember;
    private boolean earlierPensionMember;
    private long uan;
    private Date dateOfExit;
    private long schemeCertificateNumber;
    private long ppoNumber;
    private boolean internationalWorker;
    private String countryOfOrigin;
    private long passportNumber;
    private Date passportValidFrom;
    private Date passportValidTo;
    private String educationalQualification;
    private String maritalStatus;
    private boolean speciallyAble;
    private String speciallyAbleCategory;

    // Bank Details
    private String bankName;
    private long bankNumber;
    private String bankRemarks;

    // Aadhar Details
    private String aadharName;
    private long aadharNumber;
    private String aadharRemarks;

    // PAN Details
    private String panName;
    private String panNumber;
    private String panRemarks;

    // Passport Details
    private String passportName;
    private String passportNumber2;
    private String passportRemarks;

    // Driving License Details
    private String drivingLicenceName;
    private String drivingLicenceNumber;
    private String drivingLicenceRemarks;

    // Election Card Details
    private String electionCardName;
    private String electionCardNumber;
    private String electionCardRemarks;

    // Ration Card Details
    private String rationCardName;
    private String rationCardNumber;
    private String rationCardRemarks;

    // ESIC Card Details
    private String esicCardName;
    private String esicCardNumber;
    private String esicCardRemarks;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private UserEntity userEntity;
}
