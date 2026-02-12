package com.rkt.app.service;

import com.rkt.app.dto.requestDto.employee.EmployeeDto;

import java.io.IOException;
import java.util.List;
import java.util.zip.DataFormatException;

public interface EmployeeService {
    void addNewEmployee(EmployeeDto employeeDto);

    List<?> getAllEmployee(int manager);

    void updateEmployee(EmployeeDto employeeDto);

    void uploadImage(String image, long employeeId) throws IOException;

    String getImage(long employeeId) throws IOException, DataFormatException;

    List<?> getEmployeeNameId(int manager);

    Object getEmployeeNameIdForManager();

    Object getEmployeeNameIdForAdmin();
}
