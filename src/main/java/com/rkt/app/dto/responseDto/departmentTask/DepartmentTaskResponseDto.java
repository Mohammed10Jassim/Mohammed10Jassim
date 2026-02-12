package com.rkt.app.dto.responseDto.departmentTask;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepartmentTaskResponseDto {

    private Long taskId;
    private String taskName;
    private String taskDescription;
    private Long departmentCode;
    private String departmentName;
    private boolean status;
}
