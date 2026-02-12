package com.rkt.app.dto.requestDto.employee;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeNameIdDto {
    private long code;
    private long empId;
    private String name;

}
