package com.rkt.app.entity.onboardingFormsEntity;

import com.rkt.app.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentGratuityFormEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "establishment_name_address")
    private String establishmentNameAddress;


    @Column(name = "notice_date")
    private LocalDate noticeDate;

    @Column(name = "nominee_name_1")
    private String nomineeName1;

    @Column(name = "nominee_name_2")
    private String nomineeName2;

    @Column(name = "nominee_name_3")
    private String nomineeName3;

    @Column(name = "nominee_relation_1")
    private String nomineeRelation1;

    @Column(name = "nominee_relation_2")
    private String nomineeRelation2;

    @Column(name = "nominee_relation_3")
    private String nomineeRelation3;

    @Column(name = "nominee_age_1")
    private int nomineeAge1;

    @Column(name = "nominee_age_2")
    private int nomineeAge2;

    @Column(name = "nominee_age_3")
    private int nomineeAge3;

    @Column(name = "nominee_share_1")
    private double nomineeShare1;

    @Column(name = "nominee_share_2")
    private double nomineeShare2;

    @Column(name = "nominee_share_3")
    private double nomineeShare3;

    @Column(name = "employee_name")
    private String employeeName;

    @Column
    private String sex;

    @Column
    private String religion;

    @Column(name = "marital_status")
    private String martialStatus;

    @Column(name = "department_or_branch")
    private String departmentOrBranch;

    @Column(name = "post_held_with_ticket_number")
    private String postHeldWithTicketNumber;

    @Column(name = "date_of_appointment")
    private LocalDate dateOfAppointment;

    @Column
    private String village;

    @Column
    private String thana;

    @Column(name = "sub_division")
    private String subDivision;

    @Column(name = "post_office")
    private String postOffice;

    @Column
    private String district;

    @Column
    private String state;

    @Column
    private String place;

    @Column
    private String signature;

    @Column(name = "witness_name_address_1")
    private String witnessNameAndAddress1;

    @Column(name = "witness_name_address_2")
    private String witnessNameAndAddress2;

    @Column(name = "witness_signature_1")
    private String witness1Signature;

    @Column(name = "witness_signature_2")
    private String witness2Signature;

    @Column(name = "employer_reference_number")
    private String employerReferenceNumber;

    @Column
    private LocalDate date;

    @Column(name = "employee_ack_date")
    private LocalDate employeeAcknowledgedDate;

    @Column(name = "employee_signature")
    private String employeeSignature;

    @Column(name = "isemployee_refrenece")
    private boolean isEmployeeReference;

    @Column(name="referal_no")
    private String referenceNo;

    @OneToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "userId", referencedColumnName = "id",nullable = false,unique = true)
    private UserEntity userEntity;
}
