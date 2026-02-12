package com.rkt.app.dto.responseDto.departmentTask;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentTaskDropdownDto {
    private Long taskId;
    private String taskName;
}
