package com.rkt.app.dto.requestDto.employee;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeDto {
    private long code;
    private long empId;
    private String name;
    private String type;
    private String gender;
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date dob;
    @Email(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")
    private String mail;
    private long phone;
    private String address;
    private String state;
    private String country;
    private long zipCode;
    private boolean manager;
    private String department;
    private long managerId;
    private String managerName;
    private long userId;
}
