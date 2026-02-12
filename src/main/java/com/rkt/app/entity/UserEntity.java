package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;


import java.util.Date;
import java.util.Set;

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
    private String name;
    private int age;
    private String email;
    private String password;
    private long manager;
    private int status;
    private Date lastAssetAckSent;

    @ManyToMany(cascade = CascadeType.ALL
            ,fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_role",
            joinColumns = @JoinColumn(name = "user_id",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "role_id",referencedColumnName = "roleId")
    )
    @JsonIgnore
    @JsonManagedReference
    private Set<RolesEntity> setOfRoles;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "assignedUser")
    @JsonIgnore
    private Set<TaskEntity> setOfTask;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "user_assigned_project",
            joinColumns ={
                @JoinColumn(name = "user_id",referencedColumnName = "id")
            },
            inverseJoinColumns = {
                @JoinColumn(name = "project_id",referencedColumnName = "id")
            }
    )
    @JsonManagedReference
    @JsonIgnore
    private Set<ProjectEntity> projectEntitySet;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "userEntity")
    @JsonIgnore
    private Set<AssetEntity> setOfAsset;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userEntity")
    @JsonIgnore
    private Set<TicketEntity> setOfTicket;

    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL)
    @JsonIgnore
    private EmployeeEntity employeeEntity;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userEntity")
    @JsonIgnore
    private Set<AppraisalFormEntity> setOfAppraisalFormEntity ;

}
