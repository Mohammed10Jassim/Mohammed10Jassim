package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "asset_history")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AssetHistoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long empId;
    private String name;
    private Date assignedDate;
    private Date returnDate;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private AssetEntity assetEntity;
}
