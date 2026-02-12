package com.rkt.app.dto.requestDto.task;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserTaskListDto {
    private long id;
    private boolean billable;
    private int minutes;
    private String taskTitle;
    private String taskDescription;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date taskDate;
    private String projectName;

}
