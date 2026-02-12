package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "menu_child")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class MenuChildEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String path;
    private String icon;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private MenuParentEntity parentMenu;

    @ManyToMany(cascade = CascadeType.ALL
            ,fetch = FetchType.EAGER)
    @JoinTable(
            name = "subMenu_role",
            joinColumns = @JoinColumn(name = "subMenu_id",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "role_id",referencedColumnName = "roleId")
    )
    @JsonIgnore
    @JsonManagedReference
    private Set<RolesEntity> setOfRoles;
}
