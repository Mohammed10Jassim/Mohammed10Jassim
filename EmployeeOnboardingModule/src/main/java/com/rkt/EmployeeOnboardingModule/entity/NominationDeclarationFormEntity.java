package com.rkt.EmployeeOnboardingModule.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class NominationDeclarationFormEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_name", nullable = false)
    private String employeeName;

    @Column(name = "father_name", nullable = false)
    private String fatherName;

    @Column(nullable = false)
    private String designation;

    @Column(name = "nominee_name")
    private String nomineeName;

    @Column(name = "nominee_relation")
    private String nomineeRelation;

    @Column(name = "employee_signature")
    private String employeeSignature;

    @Column(name = "present_address", length = 500)
    private String presentAddress;

    @Column(name = "permanent_address", length = 500)
    private String permanentAddress;

    @Column(name = "witness_name_1")
    private String witnessName1;

    @Column(name = "witness_name_2")
    private String witnessName2;

    @Column(name = "witness_signature_1")
    private String witness1Signature;

    @Column(name = "witness_signature_2")
    private String witness2Signature;

    @OneToOne
    @JoinColumn(name="userId",referencedColumnName = "id")
    private UserEntity userEntity;
}
