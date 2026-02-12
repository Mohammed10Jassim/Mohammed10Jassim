package com.rkt.app.service;

import com.rkt.app.dto.requestDto.departmentTask.DepartmentTaskRequestDto;
import com.rkt.app.dto.responseDto.departmentTask.DepartmentTaskDropdownDto;
import com.rkt.app.dto.responseDto.departmentTask.DepartmentTaskResponseDto;

import java.util.List;

public interface DepartmentTaskService {

    List<DepartmentTaskResponseDto> createDepartmentTask(DepartmentTaskRequestDto requestDto);

    List<DepartmentTaskResponseDto> getTasksForLoggerInUser();

    List<DepartmentTaskDropdownDto> getTaskDropdownForLoggedInUser();

}
