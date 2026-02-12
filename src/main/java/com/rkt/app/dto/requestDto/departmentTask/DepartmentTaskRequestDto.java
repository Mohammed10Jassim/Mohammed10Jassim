package com.rkt.app.dto.requestDto.departmentTask;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentTaskRequestDto {

    @NotNull(message = "Department code must not be null")
    private Long departmentCode;
    List<TaskDto> tasks;
}
