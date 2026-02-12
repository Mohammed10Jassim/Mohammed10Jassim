package com.rkt.app.entity.onboardingFormsEntity;

import com.rkt.app.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "pf_form")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PfFormEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private LocalDate dob;
    private String fhName;
    private String relationship;
    private String gender;
    private String mobile;
    private String email;
    private boolean earlierPfMember;
    private boolean earlierPensionMember;
    private String uan;
    private LocalDate dateOfExit;
    private long schemeCertificateNumber;
    private long ppoNumber;
    private boolean internationalWorker;
    private String countryOfOrigin;
    private String passportNumber;
    private String passportName;
    private String passportRemarks;
    private Date passportValidFrom;
    private Date passportValidTo;
    private String educationalQualification;
    private String maritalStatus;
    private boolean speciallyAble;
    private String speciallyAbleCategory;

    // Bank Details
    private String bankName;
    private String bankNumber;
    private String bankRemarks;

    // Aadhar Details
    private String aadharName;
    private String aadharNumber;
    private String aadharRemarks;

    // PAN Details
    private String panName;
    private String panNumber;
    private String panRemarks;


    // Driving License Details
    private String drivingLicenceName;
    private String drivingLicenceNumber;
    private String drivingLicenceRemarks;


    // ESIC Card Details
    private String esicCardName;
    private String esicCardNumber;
    private String esicCardRemarks;

    @OneToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "id",nullable = false,unique = true)
    private UserEntity userEntity;
}
