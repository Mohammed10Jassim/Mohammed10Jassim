package com.rkt.app.service;

import com.rkt.app.dto.requestDto.appraisalForm.AppraisalFormManagerDto;
import com.rkt.app.dto.requestDto.appraisalForm.AppraisalFormUserDto;

import java.util.List;
import java.util.Map;

public interface AppraisalFormService {
    void addNewAppraisalForm(AppraisalFormUserDto appraisalFormDto);

    void updateAppraisalForm(AppraisalFormManagerDto appraisalFormManagerDto);

    List<?> getAppraisalForm(long userId, int year, int month);

    Map<?,?> employeeFeedbackInfo(int month, int year);

    List<Map<?,?>> getUserStats(int year);

    Map<?,?> employeeFeedbackInfoForManager(int month, int year);

    Object getAnnualAppraisalForm(int year, long userId);
}
