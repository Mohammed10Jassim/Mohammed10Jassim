package com.rkt.EmployeeOnboardingModule.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false)
    private long manager;

    @Column(nullable = false)
    private int status;

    @Column(name = "last_asset_ack_sent")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastAssetAckSent;

    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL)
    @JsonIgnore
    private PfFormEntity pfFormEntity;

    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL)
    @JsonIgnore
    private EsicFormEntity esicFormEntity;

    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL)
    @JsonIgnore
    private RevisedFormEntity revisedFormEntity;

    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL)
    @JsonIgnore
    private NonDisclosureAgreementFormEntity nonDisclosureAgreementFormEntity;

    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL)
    @JsonIgnore
    private PaymentGratuityFormEntity paymentGratuityFormEntity;

    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL)
    @JsonIgnore
    private NominationDeclarationFormEntity nominationDeclarationFormEntity;
}
