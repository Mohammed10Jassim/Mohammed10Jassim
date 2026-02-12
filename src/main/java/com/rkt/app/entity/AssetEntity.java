package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
//import com.rkt.app.enums.AssetStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "asset")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AssetEntity {
//     for asset details
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
    private String code;
    @Column(unique = true)
    private String serial;
    private String manufacturer;
    private String model;
    private String country;
    private String location;
    private Date issuedAt;

//    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private String status;

    //    Purchase Details
    private String vendorName;
    private Date purchaseDate;
    private Date warrantyExpiredDate;
    private String warrantyAmcStatus;

    //    Configuration Details
//    private double cost;
    private String cpu;
    private String hdd;
    private String memory;
    private String operatingSystem;


    //    Accessories Details
    private String accessories;
    private String remarks;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private CategoryEntity categoryEntity;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private UserEntity userEntity;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "assetEntity")
    @JsonIgnore
    private Set<AssetHistoryEntity> setOfAssetHistory;



}
