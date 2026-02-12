package com.rkt.app.dto.requestDto.appraisalForm;

import com.rkt.app.entity.EmployeeEntity;
import com.rkt.app.entity.UserEntity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppraisalFormUserDto {
    private long id;

    private int qow;
    private int anp;
    private int rnd;
    private int cs;
    private int jndm;
    private int attitude;
    private int cse;
    private int inf;
    private int cnt;
    private int kop;
    private int tnd;
    // Columns for employee review
    private String qowER;
    private String anpER;
    private String rndER;
    private String csER;
    private String jndmER;
    private String attitudeER;
    private String cseER;
    private String infER;
    private String cntER;
    private String kopER;
    private String tndER;

    private LocalDate date;
    private int month;
    private int year;
    private EmployeeEntity employeeEntity;
}
