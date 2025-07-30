package com.rkt.EmployeeOnboardingModule.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "non_disclosure_agreement_form")
public class NonDisclosureAgreementFormEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "agreement_date", nullable = false)
    private LocalDate agreementDate;

    @Column(name = "company_name", nullable = false, length = 100)
    private String companyName;

    @Column(name = "employee_name", nullable = false, length = 100)
    private String employeeName;

    @Column(name = "signed_date", nullable = false)
    private LocalDate signedDate;

    @Column(name = "company_signature", nullable = false, length = 255)
    private String companySignature;

    @Column(name = "employee_signature", nullable = false, length = 255)
    private String employeeSignature;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private UserEntity userEntity;
}
