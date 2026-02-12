package com.rkt.app.mail;

import com.rkt.app.entity.EmployeeEntity;
import com.rkt.app.entity.MailTemplateEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.repository.AppraisalFormRepository;
import com.rkt.app.repository.MailTemplateRepository;
import com.rkt.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Optional;

@Component
public class FeedbackFormUtil {

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MailService mailService;

    @Autowired
    private AppraisalFormRepository appraisalFormRepository;

    public void sendFeedbackFormAlertToAdminAndManager(UserEntity userEntity,
                                                       EmployeeEntity employeeEntity,
                                                       int month,
                                                       int year,
                                                       LocalDate date){
        String[] monthName = {"January", "February", "March", "April",
                "May", "June", "July", "August",
                "September", "October", "November", "December"};

        UserEntity manager= userRepository.findById(userEntity.getManager())
                .orElseThrow(()-> new UserNotPresentException("Manager not found"));


        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(3000)
                .orElseThrow(()->new GeneralException("Mail template not found"));

        String rawBody = mailTemplateEntity.getContent();
        String rawSubject = mailTemplateEntity.getSubject();

        String mailBody = String.format(rawBody,
                employeeEntity.getName(),
                employeeEntity.getEmpId(),
                employeeEntity.getName(),
                monthName[month-1],
                year,
                date);
        String mailSubject = String.format(rawSubject,employeeEntity.getName());
        String from = mailTemplateEntity.getFromEmail();

        String[] listOfAdministratorMail = userRepository.findAdministratorMailList();

        mailService.sendmail(from,mailSubject,mailBody,manager.getEmail());
        mailService.sendmail(from,mailSubject,mailBody,listOfAdministratorMail);
//        mailService.sendmail(from,mailSubject,mailBody,"anurag.chauhan@kirtitec.com");

    }

    public void sendFeedbackFormAlertToUser(UserEntity userEntity){

        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(3001)
                .orElseThrow(()->new GeneralException("Mail template not found"));

        String rawBody = mailTemplateEntity.getContent();

        String mailBody = String.format(rawBody,userEntity.getName());
        String mailSubject = mailTemplateEntity.getSubject();
        String from = mailTemplateEntity.getFromEmail();

        mailService.sendmail(from,mailSubject,mailBody,userEntity.getEmail());
//        mailService.sendmail(from,mailSubject,mailBody,"anurag.chauhan@kirtitec.com");

    }

    public void monthlyFeedbackFormAlertToUser(){

        String[] userMail = appraisalFormRepository.getUserNotInFeedbackForm();
        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(3002)
                .orElseThrow(()->new GeneralException("Mail template not found"));

        if (!mailTemplateEntity.isScheduler()) {
            return;
        }

        String mailBody = mailTemplateEntity.getContent();
        String mailSubject = mailTemplateEntity.getSubject();
        String from = mailTemplateEntity.getFromEmail();

        for(String mail : userMail){
            mailService.sendmail(from,mailSubject,mailBody,mail);
//            System.out.println("mail sent");
//            mailService.sendmail(from,mailSubject,mailBody,"mamchandp14@gmail.com");
        }
    }
}
