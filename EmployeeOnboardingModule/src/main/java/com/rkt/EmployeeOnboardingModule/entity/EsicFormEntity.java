package com.rkt.EmployeeOnboardingModule.entity;



import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "esicForm")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EsicFormEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    //(A)Insured Person's particulars
    private String insuranceNo;
    private String name;
    private String fhName;
    private Date dob;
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
    private Date dateOfAppointment;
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
    private Date dobOfFamilyParticular1;
    private String relationOfFamilyParticular1;
    private boolean residingWithHim1;
    private String townOfFamilyParticular1;
    private String stateOfFamilyParticular1;
    private String nameOfFamilyParticular2;
    private Date dobOfFamilyParticular2;
    private String relationOfFamilyParticular2;
    private boolean residingWithHim2;
    private String townOfFamilyParticular2;
    private String stateOfFamilyParticular2;
    private String nameOfFamilyParticular3;
    private Date dobOfFamilyParticular3;
    private String relationOfFamilyParticular3;
    private boolean residingWithHim3;
    private String townOfFamilyParticular3;
    private String stateOfFamilyParticular3;
    private String nameOfFamilyParticular4;
    private Date dobOfFamilyParticular4;
    private String relationOfFamilyParticular4;
    private boolean residingWithHim4;
    private String townOfFamilyParticular4;
    private String stateOfFamilyParticular4;
    private String nameOfFamilyParticular5;
    private Date dobOfFamilyParticular5;
    private String relationOfFamilyParticular5;
    private boolean residingWithHim5;
    private String townOfFamilyParticular5;
    private String stateOfFamilyParticular5;
    @OneToOne
    @JoinColumn(name = "userId",referencedColumnName = "id")
    private UserEntity userEntity;
}