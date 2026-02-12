package com.rkt.app.entity.onboardingFormsEntity;

import com.rkt.app.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "revisedForm")
public class RevisedFormEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String fatherHusbandName;
    private LocalDate dateOfBirth;
    private String sex;
    private String martialStatus;
    private long accountNumber;
    private String permanentAddress;
    private String temporaryAddress;
    private String nomineeName;
    private String nomineeAddress;
    private String nomineeRelation;
    private LocalDate nomineeDateOfBirth;
    private double nomineeShare;
    private boolean isNomineeMinor;
    private String nomineeGuardianNameRelationAddress;

    private String familyMember1;
    private String familyMember2;
    private String familyMember3;
    private String familyMember4;
    private String addrress1;
    private String addrress2;
    private String addrress3;
    private String addrress4;
    private LocalDate dateOfBirth1;
    private LocalDate dateOfBirth2;
    private LocalDate dateOfBirth3;
    private LocalDate dateOfBirth4;
    private String relation1;
    private String relation2;
    private String relation3;
    private String relation4;

    private String widowPensionNomineeNameAndAddress1;
    private String widowPensionNomineeNameAndAddress2;
    private String widowPensionNomineeNameAndAddress3;
    private String widowPensionNomineeNameAndAddress4;

    private LocalDate widowPensionNomineeDateOfBirth1;
    private LocalDate widowPensionNomineeDateOfBirth2;
    private LocalDate widowPensionNomineeDateOfBirth3;
    private LocalDate widowPensionNomineeDateOfBirth4;

    private String widowPensionNomineeRelation1;
    private String widowPensionNomineeRelation2;
    private String widowPensionNomineeRelation3;
    private String widowPensionNomineeRelation4;

    @OneToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "id",nullable = false,unique = true)
    private UserEntity userEntity;
}