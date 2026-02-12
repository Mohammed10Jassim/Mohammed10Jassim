package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "department")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "code_seq_generator")
    @SequenceGenerator(name = "code_seq_generator", sequenceName = "code_sequence", allocationSize = 1, initialValue = 100000000)
    @Column(nullable = false, unique = true)
    private long code;
    @Column(unique = true)
    private String departmentName;

//    private String managerId;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "managerId", referencedColumnName = "id")
    private UserEntity manager;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "departmentEntity")
    @JsonIgnore
    private Set<EmployeeEntity> setOfEmployee;

    @Builder
    public DepartmentEntity(String departmentName, UserEntity manager) {
        this.departmentName = departmentName;
        this.manager = manager;
    }

}
