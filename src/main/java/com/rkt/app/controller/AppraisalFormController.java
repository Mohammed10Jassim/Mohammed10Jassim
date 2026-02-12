package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.appraisalForm.AppraisalFormManagerDto;
import com.rkt.app.dto.requestDto.appraisalForm.AppraisalFormUserDto;
import com.rkt.app.service.AppraisalFormService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Year;

@RestController
@RequestMapping("/appraisalForm")
public class AppraisalFormController {

    @Autowired
    private AppraisalFormService appraisalFormService;

    @PostMapping("/add-appraisal-form")
    public ResponseEntity<?> addNewAppraisalForm(@RequestBody() AppraisalFormUserDto appraisalFormDto){
//        System.out.println("inside add appraisal form controller");
//        System.out.println(appraisalFormDto);
        appraisalFormService.addNewAppraisalForm(appraisalFormDto);
        return ResponseEntity.ok("Appraisal points added");
    }

    @PutMapping("/update-appraisal-form")
    public ResponseEntity<?> updateAppraisalForm(@RequestBody() AppraisalFormManagerDto appraisalFormManagerDto){
        appraisalFormService.updateAppraisalForm(appraisalFormManagerDto);
        return ResponseEntity.ok("Appraisal points added and reviewed successfully ");
    }

    @GetMapping("/get-appraisal-form")
    public ResponseEntity<?> getAppraisalForm(@RequestParam(required = false , name = "userId",defaultValue = "0") long userId ,
                                              @RequestParam(name = "year") int year ,
                                              @RequestParam(required = false, name = "month" ,defaultValue = "0") int month){
//        System.out.println(userId+"--------" + year+"------------" + month);
       return ResponseEntity.ok(appraisalFormService.getAppraisalForm(userId, year, month));
    }

    @GetMapping("/employee-feedback-info")
    public ResponseEntity<?> employeeFeedbackInfo(@RequestParam(name = "month") int month,
                                                  @RequestParam(name = "year") int year){
        return ResponseEntity.ok(appraisalFormService.employeeFeedbackInfo(month,year));
    }

    @GetMapping("/get-user-stats")
    public ResponseEntity<?> getUserStats(@RequestParam(name = "year") int year){
        return ResponseEntity.ok(appraisalFormService.getUserStats(year));
    }

    @GetMapping("/employee-feedback-info-for-manager")
    public ResponseEntity<?> employeeFeedbackInfoForManager(@RequestParam(name = "month") int month,
                                                  @RequestParam(name = "year") int year){
        return ResponseEntity.ok(appraisalFormService.employeeFeedbackInfoForManager(month,year));
    }

    @GetMapping("/get-annual-appraisal-form")
    public ResponseEntity<?> annualAppraisalForm(@RequestParam(name = "year") int year,
                                                 @RequestParam(name = "userId") long userId){
        return ResponseEntity.ok(appraisalFormService.getAnnualAppraisalForm(year,userId));
    }

}
