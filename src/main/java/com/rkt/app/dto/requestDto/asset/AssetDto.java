package com.rkt.app.dto.requestDto.asset;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rkt.app.enums.AssetStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssetDto {
    private long id;
    @NotBlank
    private String code;
    @NotBlank
    private String location;
    @NotBlank
    private String country;
    @NotBlank
    private String manufacturer;
    @NotBlank
    private String model;
    @NotBlank
    private String serial;
    private String category;
    private long categoryId;
    private String status;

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

    // Helper method enum conversion ke liye
//    public AssetStatus getAssetStatusEnum() {
//        if (status == null || status.isBlank()) {
//            return null;
//        }
//        return AssetStatus.valueOf(status.toUpperCase());
//    }
}
