package com.rkt.app.dto.requestDto.department;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepartmentRequestDto {
    private long code;
    private String department;
    private Long managerId;
    private String managerName;
}
