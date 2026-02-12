package com.rkt.app.dto.requestDto.departmentTask;

import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDto {

    @NotBlank(message = "Task name must not be blank")
    private String taskName;
    private String taskDescription;
}
