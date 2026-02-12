package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "category")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String category;
    private String type;
    private boolean visibleToUser;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "categoryEntity")
    @JsonIgnore
    private Set<AssetEntity> setOfAssetEntity;
}
