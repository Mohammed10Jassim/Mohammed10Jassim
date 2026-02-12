package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "roles")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class RolesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long roleId;

    @Column(unique = true)
    private String role;
    @Column(name = "role description")
    private String roleDescription;

    @ManyToMany(cascade = CascadeType.ALL,mappedBy = "setOfRoles")
    @JsonIgnore
    @JsonBackReference
    private Set<UserEntity> setOfUsers;

    @ManyToMany(cascade = CascadeType.ALL,mappedBy = "setOfRoles")
    @JsonIgnore
    @JsonBackReference
    private Set<MenuParentEntity> setOfMenuParent ;

    @ManyToMany(cascade = CascadeType.ALL,mappedBy = "setOfRoles")
    @JsonIgnore
    @JsonBackReference
    private Set<MenuChildEntity> setOfMenuChild ;
}
