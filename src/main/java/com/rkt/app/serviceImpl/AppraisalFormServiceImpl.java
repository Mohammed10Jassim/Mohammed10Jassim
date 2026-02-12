package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.appraisalForm.AppraisalFormManagerDto;
import com.rkt.app.dto.requestDto.appraisalForm.AppraisalFormUserDto;
import com.rkt.app.dto.responseDto.AppraisalForm.AppraisalFormResponseDto;
import com.rkt.app.dto.responseDto.project.ProjectNameIdDto;
import com.rkt.app.entity.AppraisalFormEntity;
import com.rkt.app.entity.EmployeeEntity;
import com.rkt.app.entity.ProjectEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.mail.FeedbackFormUtil;
import com.rkt.app.repository.AppraisalFormRepository;
import com.rkt.app.repository.EmployeeRepository;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.AppraisalFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.IsoFields;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AppraisalFormServiceImpl implements AppraisalFormService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AppraisalFormRepository appraisalFormRepository;

    @Autowired
    private FeedbackFormUtil feedbackFormUtil;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void addNewAppraisalForm(AppraisalFormUserDto appraisalFormUserDto) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long id =  customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));
        EmployeeEntity employeeEntity = employeeRepository.findByUserEntity_Id(id);

        LocalDate dateOfFormCreated = LocalDate.now();
        int month = appraisalFormUserDto.getMonth();
        int year = appraisalFormUserDto.getYear();
        System.out.println(month);
        System.out.println(year);
        List<AppraisalFormEntity> existingRecords = appraisalFormRepository.findByUserIdAndRecordDateBetween(id, month, year);

        if (!existingRecords.isEmpty()){
            throw new GeneralException("Record already exists for this Month of Year");
        }
        int CURRENT_YEAR = LocalDate.now().getYear();
        int CURRENT_MONTH = LocalDate.now().getMonthValue();

        if(year > CURRENT_YEAR) {
            throw new GeneralException("you can not fill feedback for future year ");
        }
        if(year == CURRENT_YEAR && month > CURRENT_MONTH) {
            throw new GeneralException("you cannot fill feedback for future month");
        }


//        if (year>LocalDate.now().getYear() && month>LocalDate.now().getMonthValue()){
//            throw new GeneralException("you can not fill future feedback");
//        }

        AppraisalFormEntity appraisalFormEntity = AppraisalFormEntity
                .builder()
                .qow(appraisalFormUserDto.getQow())
                .anp(appraisalFormUserDto.getAnp())
                .rnd(appraisalFormUserDto.getRnd())
                .cs(appraisalFormUserDto.getCs())
                .jndm(appraisalFormUserDto.getJndm())
                .attitude(appraisalFormUserDto.getAttitude())
                .cse(appraisalFormUserDto.getCse())
                .inf(appraisalFormUserDto.getInf())
                .cnt(appraisalFormUserDto.getCnt())
                .kop(appraisalFormUserDto.getKop())
                .tnd(appraisalFormUserDto.getTnd())
                .qowER(appraisalFormUserDto.getQowER())
                .anpER(appraisalFormUserDto.getAnpER())
                .rndER(appraisalFormUserDto.getRndER())
                .csER(appraisalFormUserDto.getCsER())
                .jndmER(appraisalFormUserDto.getJndmER())
                .attitudeER(appraisalFormUserDto.getAttitudeER())
                .cseER(appraisalFormUserDto.getCseER())
                .infER(appraisalFormUserDto.getInfER())
                .cntER(appraisalFormUserDto.getCntER())
                .kopER(appraisalFormUserDto.getKopER())
                .tndER(appraisalFormUserDto.getTndER())
                .month(appraisalFormUserDto.getMonth())
                .year(appraisalFormUserDto.getYear())
                .date(dateOfFormCreated)
                .userEntity(userEntity)
                .isComplete(1)
                .build();

        feedbackFormUtil.sendFeedbackFormAlertToAdminAndManager(userEntity,employeeEntity,month,year, dateOfFormCreated);
        appraisalFormRepository.save(appraisalFormEntity);
    }

    @Override
    public void updateAppraisalForm(AppraisalFormManagerDto appraisalFormManagerDto) {
        long id = appraisalFormManagerDto.getId();

        AppraisalFormEntity appraisalFormEntity = appraisalFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("Appraisal Form not found"));

        appraisalFormEntity.setM_qow(appraisalFormManagerDto.getM_qow());
        appraisalFormEntity.setM_anp(appraisalFormManagerDto.getM_anp());
        appraisalFormEntity.setM_rnd(appraisalFormManagerDto.getM_rnd());
        appraisalFormEntity.setM_cs(appraisalFormManagerDto.getM_cs());
        appraisalFormEntity.setM_jndm(appraisalFormManagerDto.getM_jndm());
        appraisalFormEntity.setM_attitude(appraisalFormManagerDto.getM_attitude());
        appraisalFormEntity.setM_cse(appraisalFormManagerDto.getM_cse());
        appraisalFormEntity.setM_inf(appraisalFormManagerDto.getM_inf());
        appraisalFormEntity.setM_cnt(appraisalFormManagerDto.getM_cnt());
        appraisalFormEntity.setM_kop(appraisalFormManagerDto.getM_kop());
        appraisalFormEntity.setM_tnd(appraisalFormManagerDto.getM_tnd());
        appraisalFormEntity.setM_qowMR(appraisalFormManagerDto.getM_qowMR());
        appraisalFormEntity.setM_anpMR(appraisalFormManagerDto.getM_anpMR());
        appraisalFormEntity.setM_rndMR(appraisalFormManagerDto.getM_rndMR());
        appraisalFormEntity.setM_csMR(appraisalFormManagerDto.getM_csMR());
        appraisalFormEntity.setM_jndmMR(appraisalFormManagerDto.getM_jndmMR());
        appraisalFormEntity.setM_attitudeMR(appraisalFormManagerDto.getM_attitudeMR());
        appraisalFormEntity.setM_cseMR(appraisalFormManagerDto.getM_cseMR());
        appraisalFormEntity.setM_infMR(appraisalFormManagerDto.getM_infMR());
        appraisalFormEntity.setM_cntMR(appraisalFormManagerDto.getM_cntMR());
        appraisalFormEntity.setM_kopMR(appraisalFormManagerDto.getM_kopMR());
        appraisalFormEntity.setM_tndMR(appraisalFormManagerDto.getM_tndMR());
        appraisalFormEntity.setComment(appraisalFormManagerDto.getComment());
        appraisalFormEntity.setIsComplete(2);

        feedbackFormUtil.sendFeedbackFormAlertToUser(appraisalFormEntity.getUserEntity());
        appraisalFormRepository.save(appraisalFormEntity);
    }

    @Override
    public List<?> getAppraisalForm(long userId, int year, int month) {

        List<AppraisalFormResponseDto> appraisalFormResponseDtoList = new ArrayList<>();

        if (userId != 0) {

            List<AppraisalFormEntity> appraisalFormEntityList = appraisalFormRepository.findAppraisalFormEntityByUserYearMonth(userId,year,month);

            if (appraisalFormEntityList.isEmpty()) throw new GeneralException("Feedback form is not found");

            for (AppraisalFormEntity appraisalFormEntity : appraisalFormEntityList) {
                AppraisalFormResponseDto appraisalFormResponseDto = AppraisalFormResponseDto
                        .builder()
                        .id(appraisalFormEntity.getId())
                        .qow(appraisalFormEntity.getQow())
                        .anp(appraisalFormEntity.getAnp())
                        .rnd(appraisalFormEntity.getRnd())
                        .cs(appraisalFormEntity.getCs())
                        .jndm(appraisalFormEntity.getJndm())
                        .attitude(appraisalFormEntity.getAttitude())
                        .cse(appraisalFormEntity.getCse())
                        .inf(appraisalFormEntity.getInf())
                        .cnt(appraisalFormEntity.getCnt())
                        .kop(appraisalFormEntity.getKop())
                        .tnd(appraisalFormEntity.getTnd())
                        .qowER(appraisalFormEntity.getQowER())
                        .anpER(appraisalFormEntity.getAnpER())
                        .rndER(appraisalFormEntity.getRndER())
                        .csER(appraisalFormEntity.getCsER())
                        .jndmER(appraisalFormEntity.getJndmER())
                        .attitudeER(appraisalFormEntity.getAttitudeER())
                        .cseER(appraisalFormEntity.getCseER())
                        .infER(appraisalFormEntity.getInfER())
                        .cntER(appraisalFormEntity.getCntER())
                        .kopER(appraisalFormEntity.getKopER())
                        .tndER(appraisalFormEntity.getTndER())
                        .m_qow(appraisalFormEntity.getM_qow())
                        .m_anp(appraisalFormEntity.getM_anp())
                        .m_rnd(appraisalFormEntity.getM_rnd())
                        .m_cs(appraisalFormEntity.getM_cs())
                        .m_jndm(appraisalFormEntity.getM_jndm())
                        .m_attitude(appraisalFormEntity.getM_attitude())
                        .m_cse(appraisalFormEntity.getM_cse())
                        .m_inf(appraisalFormEntity.getM_inf())
                        .m_cnt(appraisalFormEntity.getM_cnt())
                        .m_kop(appraisalFormEntity.getM_kop())
                        .m_tnd(appraisalFormEntity.getM_tnd())
                        .m_qowMR(appraisalFormEntity.getM_qowMR())
                        .m_anpMR(appraisalFormEntity.getM_anpMR())
                        .m_rndMR(appraisalFormEntity.getM_rndMR())
                        .m_csMR(appraisalFormEntity.getM_csMR())
                        .m_jndmMR(appraisalFormEntity.getM_jndmMR())
                        .m_attitudeMR(appraisalFormEntity.getM_attitudeMR())
                        .m_cseMR(appraisalFormEntity.getM_cseMR())
                        .m_infMR(appraisalFormEntity.getM_infMR())
                        .m_cntMR(appraisalFormEntity.getM_cntMR())
                        .m_kopMR(appraisalFormEntity.getM_kopMR())
                        .m_tndMR(appraisalFormEntity.getM_tndMR())
                        .comment(appraisalFormEntity.getComment())
                        .month(appraisalFormEntity.getMonth())
                        .year(appraisalFormEntity.getYear())
//                        .date(appraisalFormEntity.getDate())
                        .isComplete(appraisalFormEntity.getIsComplete())
                        .build();

                appraisalFormResponseDtoList.add(appraisalFormResponseDto);
            }
        }else {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
            long id =  customUserDetails.getUserId();

//            UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new GeneralException("User not found"));

            List<AppraisalFormEntity> appraisalFormEntityList = appraisalFormRepository.findAppraisalFormEntityByUserYearMonth(id,year,month);

            if (appraisalFormEntityList.isEmpty()) throw new GeneralException("Feedback form is not found");

            for (AppraisalFormEntity appraisalFormEntity : appraisalFormEntityList) {
                AppraisalFormResponseDto appraisalFormResponseDto = AppraisalFormResponseDto
                        .builder()
                        .id(appraisalFormEntity.getId())
                        .qow(appraisalFormEntity.getQow())
                        .anp(appraisalFormEntity.getAnp())
                        .rnd(appraisalFormEntity.getRnd())
                        .cs(appraisalFormEntity.getCs())
                        .jndm(appraisalFormEntity.getJndm())
                        .attitude(appraisalFormEntity.getAttitude())
                        .cse(appraisalFormEntity.getCse())
                        .inf(appraisalFormEntity.getInf())
                        .cnt(appraisalFormEntity.getCnt())
                        .kop(appraisalFormEntity.getKop())
                        .tnd(appraisalFormEntity.getTnd())
                        .qowER(appraisalFormEntity.getQowER())
                        .anpER(appraisalFormEntity.getAnpER())
                        .rndER(appraisalFormEntity.getRndER())
                        .csER(appraisalFormEntity.getCsER())
                        .jndmER(appraisalFormEntity.getJndmER())
                        .attitudeER(appraisalFormEntity.getAttitudeER())
                        .cseER(appraisalFormEntity.getCseER())
                        .infER(appraisalFormEntity.getInfER())
                        .cntER(appraisalFormEntity.getCntER())
                        .kopER(appraisalFormEntity.getKopER())
                        .tndER(appraisalFormEntity.getTndER())
                        .m_qow(appraisalFormEntity.getM_qow())
                        .m_anp(appraisalFormEntity.getM_anp())
                        .m_rnd(appraisalFormEntity.getM_rnd())
                        .m_cs(appraisalFormEntity.getM_cs())
                        .m_jndm(appraisalFormEntity.getM_jndm())
                        .m_attitude(appraisalFormEntity.getM_attitude())
                        .m_cse(appraisalFormEntity.getM_cse())
                        .m_inf(appraisalFormEntity.getM_inf())
                        .m_cnt(appraisalFormEntity.getM_cnt())
                        .m_kop(appraisalFormEntity.getM_kop())
                        .m_tnd(appraisalFormEntity.getM_tnd())
                        .m_qowMR(appraisalFormEntity.getM_qowMR())
                        .m_anpMR(appraisalFormEntity.getM_anpMR())
                        .m_rndMR(appraisalFormEntity.getM_rndMR())
                        .m_csMR(appraisalFormEntity.getM_csMR())
                        .m_jndmMR(appraisalFormEntity.getM_jndmMR())
                        .m_attitudeMR(appraisalFormEntity.getM_attitudeMR())
                        .m_cseMR(appraisalFormEntity.getM_cseMR())
                        .m_infMR(appraisalFormEntity.getM_infMR())
                        .m_cntMR(appraisalFormEntity.getM_cntMR())
                        .m_kopMR(appraisalFormEntity.getM_kopMR())
                        .m_tndMR(appraisalFormEntity.getM_tndMR())
                        .comment(appraisalFormEntity.getComment())
                        .month(appraisalFormEntity.getMonth())
                        .year(appraisalFormEntity.getYear())
//                        .date(appraisalFormEntity.getDate())
                        .isComplete(appraisalFormEntity.getIsComplete())
                        .build();

                appraisalFormResponseDtoList.add(appraisalFormResponseDto);
            }
        }
        return appraisalFormResponseDtoList;
    }

    @Override
    public Map<?, ?> employeeFeedbackInfo(int month, int year) {

        Map<String,List<Map<?,?>>> feedbackInfo = new HashMap<>();
        List<Map<?,?>> submitted = appraisalFormRepository.getSubmittedEmployee(month,year);
//        List<Map<?,?>> notSubmitted = appraisalFormRepository.getNotSubmittedEmployee(month,year);


        return submitted.stream().collect(
                Collectors.groupingBy(
                        appraisal_form -> (long)appraisal_form.get("is_complete") == 0  ? "notSubmitted": "submitted",
                        Collectors.toList()
                )
        );
//        feedbackInfo.put("submitted",submitted);
//        feedbackInfo.put("notSubmitted",notSubmitted);
//        return feedbackInfo;
    }

    @Override
    public List<Map<?,?>> getUserStats(int year) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long userId =  customUserDetails.getUserId();
        List<Map<?,?>> userStat = appraisalFormRepository.getUserFeedbackYearlyStats(year,userId);
        return userStat;
    }

    @Override
    public Map<?, ?> employeeFeedbackInfoForManager(int month, int year) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long mangerId =  customUserDetails.getUserId();

        List<Map<?,?>> submitted = appraisalFormRepository.getSubmittedEmployeeForManager(month,year,mangerId);

        return submitted.stream().collect(
                Collectors.groupingBy(
                        appraisal_form -> (long)appraisal_form.get("is_complete") == 0  ? "notSubmitted": "submitted",
                        Collectors.toList()
                )
        );
    }

    @Override
    public Object getAnnualAppraisalForm(int year, long userId) {
        if (!userRepository.existsById(userId)){
            throw new GeneralException("Employee not found with given Employee Id");
        }
        Map<String,Object> annualData = new HashMap<>();

        Map<String, Object> result = appraisalFormRepository.getAnnualAppraisalFormData(year,userId);

        UserEntity userEntity = userRepository.findById(userId).orElseThrow(() ->new GeneralException("Employee not found with given Employee Id"));

        List<ProjectNameIdDto> list = userEntity.getProjectEntitySet().stream()
                .filter(Objects::nonNull)
                .filter(ProjectEntity::isActive)
                .map(
                        (projectEntity) -> ProjectNameIdDto.builder()
                                .projectId(projectEntity.getId())
                                .projectName(projectEntity.getProjectName())
                                .build()
                )
                .collect(Collectors.toList());

        list.add(0, ProjectNameIdDto.builder()
                .projectId(0)
                .projectName("No Project")
                .build()
        );
        annualData.put("avgAppraisalPoints" , result);
        annualData.put("Projects" , list);
        return annualData;
    }
}
