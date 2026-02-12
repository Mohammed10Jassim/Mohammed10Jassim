package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "menu_parents")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class MenuParentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String path;
    private String icon;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "parentMenu")
    @JsonIgnore
    private List<MenuChildEntity> childMenuOptionList;

    @ManyToMany(cascade = CascadeType.ALL
            ,fetch = FetchType.EAGER)
    @JoinTable(
            name = "menu_role",
            joinColumns = @JoinColumn(name = "menu_id",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "role_id",referencedColumnName = "roleId")
    )
    @JsonIgnore
    @JsonManagedReference
    private Set<RolesEntity> setOfRoles;

}
