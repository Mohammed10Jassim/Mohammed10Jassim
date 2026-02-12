package com.rkt.app.dto.responseDto.asset;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rkt.app.entity.EmployeeEntity;
import com.rkt.app.entity.UserEntity;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssetResponseDto {
    private long id;
    private String code;
    private String location;
    private String country;
    private String manufacturer;
    private String model;
    private String serial;
    private String category;
    private long categoryId;
    private String status;
    private Date issuedAt;
    private EmployeeEntity employee;
    private String department;

    //    Purchase Details
    private String vendorName;
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date purchaseDate;
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date warrantyExpiredDate;
    private String warrantyAmcStatus;

    //    Configuration Details
    private double cost;
    private String cpu;
    private String hdd;
    private String memory;
    private String operatingSystem;

    //    Accessories Details
    private String accessories;
    private String remarks;

}
