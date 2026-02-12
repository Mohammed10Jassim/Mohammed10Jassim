package com.rkt.app.dto.responseDto.role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ManagerNameIdDto {
    private long id;
    private String name;
    private long empId;
}
