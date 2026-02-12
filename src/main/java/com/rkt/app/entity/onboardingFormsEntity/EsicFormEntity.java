package com.rkt.app.entity.onboardingFormsEntity;

import com.rkt.app.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "esic_form")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EsicFormEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //(A)Insured Person's particulars
    private String insuranceNo;
    private String name;
    private String fhName;
    private LocalDate dob;
    private String maritalStatus;
    private String sex;
    //Present Address
    private String preAddress;
    private long prePin;
    private String preEmail;
    //Permanent Address
    private String perAddress;
    private long perPin;
    private String perEmail;
    private String branchOffice;
    private String dispensary;
    //(B)Employer's Particular
    private LocalDate dateOfAppointment;
    private String nameAddress;
    private String preInsuranceNo;
    private long preEmployerCode;
    private String preNameAddress;
    //(C)Details of nominee
    private String nameOfNominee;
    private String relationWithInsured;
    private String address;
    // (D)Family Particulars of Insured Person
    private String nameOfFamilyParticular1;
    private LocalDate dobOfFamilyParticular1;
    private String relationOfFamilyParticular1;
    private boolean residingWithHim1;
    private String townOfFamilyParticular1;
    private String stateOfFamilyParticular1;
    private String nameOfFamilyParticular2;
    private LocalDate dobOfFamilyParticular2;
    private String relationOfFamilyParticular2;
    private boolean residingWithHim2;
    private String townOfFamilyParticular2;
    private String stateOfFamilyParticular2;
    private String nameOfFamilyParticular3;
    private LocalDate dobOfFamilyParticular3;
    private String relationOfFamilyParticular3;
    private boolean residingWithHim3;
    private String townOfFamilyParticular3;
    private String stateOfFamilyParticular3;
    private String nameOfFamilyParticular4;
    private LocalDate dobOfFamilyParticular4;
    private String relationOfFamilyParticular4;
    private boolean residingWithHim4;
    private String townOfFamilyParticular4;
    private String stateOfFamilyParticular4;
    private String nameOfFamilyParticular5;
    private LocalDate dobOfFamilyParticular5;
    private String relationOfFamilyParticular5;
    private boolean residingWithHim5;
    private String townOfFamilyParticular5;
    private String stateOfFamilyParticular5;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false, unique = true)
    private UserEntity userEntity;

}