package com.rkt.app.dto.requestDto.asset;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignUserDto {
    private long assetId;
    private String status;
    private Date issuedAt;
    private long userId;
}
