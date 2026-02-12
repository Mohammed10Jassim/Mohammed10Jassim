package com.rkt.app.service;

import com.rkt.app.dto.requestDto.department.DepartmentRequestDto;

import java.util.List;

public interface DepartmentService {
    void addNewDepartment(DepartmentRequestDto departmentDto);

    List<?> getAllDepartment();

    void updateDepartment(DepartmentRequestDto departmentDto);
}
