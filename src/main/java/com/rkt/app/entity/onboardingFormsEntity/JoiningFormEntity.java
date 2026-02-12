package com.rkt.app.entity.onboardingFormsEntity;

import com.rkt.app.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name="joining_form")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class JoiningFormEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String employeeCode;
    private String firstName;
    private String middleName;
    private String lastName;
    private String displayName;
    private String fatherHusbandName;
    private LocalDate dateOfBirth;
    private LocalDate dateOfJoining;
    private String designation;
    private String permanentAddress;
    private String permanentCity;
    private String permanentState;
    private String permanentPinCode;
    private String permanentMobileNo;
    private String correspondenceAddress;
    private String correspondenceCity;
    private String correspondenceState;
    private String correspondencePinCode;
    private String correspondenceMobileNo;
    private String personalMobileNo;
    private String personalEmail;
    private String panNumber;
    private String aadharNumber;
    private boolean maritalStatus;
    private LocalDate anniversaryDate;
    private String spouseName;
    private LocalDate spouseDateofBirth;
    private String childName1;
    private LocalDate childDateOfBirth1;
    private String relation1;
    @Column(columnDefinition = "text")
    private String childName2;
    @Column(columnDefinition = "date")
    private LocalDate childDateOfBirth2;
    @Column(columnDefinition = "text")
    private String relation2;
    @Column(columnDefinition = "text")
    private String childName3;
    @Column(columnDefinition = "date")
    private LocalDate childDateOfBirth3;
    @Column(columnDefinition = "text")
    private String relation3;
    @Column(columnDefinition = "text")
    private String course1;
    private String institution1;
    private String boardOrUniversity1;
    private String yearOfPassing1;
    private double percentage1;
    private String course2;
    @Column(columnDefinition = "text")
    private String institution2;
    @Column(columnDefinition = "text")
    private String boardOrUniversity2;
    @Column(columnDefinition = "date")
    private String yearOfPassing2;
    private double percentage2;
    @Column(columnDefinition = "text")
    private String course3;
    @Column(columnDefinition = "text")
    private String institution3;
    @Column(columnDefinition = "text")
    private String boardOrUniversity3;
    @Column(columnDefinition = "date")
    private String yearOfPassing3;
    private double percentage3;
    @Column(columnDefinition = "text")
    private String course4;
    @Column(columnDefinition = "text")
    private String institution4;
    @Column(columnDefinition = "text")
    private String boardOrUniversity4;
    @Column(columnDefinition = "date")
    private String yearOfPassing4;
    private double percentage4;
    private String course5;
    private String institution5;
    private String boardOrUniversity5;
    @Column(columnDefinition = "text")
    private String yearOfPassing5;
    private double percentage5;
    private boolean fresher;
    private boolean experienced;
    private String organizationName1;
    private String organizationAddress1;
    private String organizationPinCode1;
    private String hrMobileNo1;
    private LocalDate doj1;
    private LocalDate dol1;
    private String uanNumber1;
    private String pfNumber1;
    private String organizationName2;
    private String organizationAddress2;
    private String organizationPinCode2;
    private String hrMobileNo2;
    private LocalDate doj2;
    private LocalDate dol2;
    private String uanNumber2;
    private String pfNumber2;
    private String nationality;
    private String religion;
    private String emergencyContactNumber;
    private String emergencyContactName;
    private String bloodGroup;
    private String bankName;
    private String branch;
    private String ifscCode;
    private String accountNumber;
    private String beneficiaryName;
    private String relatedDetails;
    private LocalDate date;
    private String hrSignature;
    private String candidateSignature;
    @OneToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "id",nullable = false, unique = true)
    private UserEntity userEntity;
}
