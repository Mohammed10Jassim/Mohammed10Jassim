package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "employee")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_code_generator")
    @SequenceGenerator(name = "emp_code_generator", sequenceName = "emp_sequence", allocationSize = 1, initialValue = 10000)
    @Column(nullable = false, unique = true)
    private long code;
    @Column(nullable = false, unique = true)
    private long empId;
    @Lob
    @Column(columnDefinition = "text")
    private String image;
    private String name;
    private String type;
    private String gender;
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date dob;
    @Column(unique = true)
    private String mail;
    @Column(unique = true)
    private long phone;
    private String address;
    private String state;
    private String country;
    private long zipCode;
    private boolean isManager;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private DepartmentEntity departmentEntity;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private UserEntity userEntity;


    @Builder
    public EmployeeEntity(
            long empId,
            String image,
            String name,
            String type,
            String gender,
            Date dob,
            String mail,
            long phone,
            String address,
            String state,
            String country,
            long zipCode,
            boolean isManager,
            DepartmentEntity departmentEntity,
            UserEntity userEntity
    ) {
        this.empId = empId;
        this.image = image;
        this.name = name;
        this.type = type;
        this.gender = gender;
        this.dob = dob;
        this.mail = mail;
        this.phone = phone;
        this.address = address;
        this.state = state;
        this.country = country;
        this.zipCode = zipCode;
        this.isManager = isManager;
        this.departmentEntity = departmentEntity;
        this.userEntity = userEntity;
    }




}
