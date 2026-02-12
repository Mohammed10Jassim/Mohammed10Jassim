package com.rkt.app.mail;

import com.rkt.app.dto.requestDto.mailTemplate.MailTemplateDto;
import com.rkt.app.entity.MailConfigEntity;
import com.rkt.app.entity.MailTemplateEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.MailConfigRepository;
import com.rkt.app.repository.MailTemplateRepository;
import com.rkt.app.service.MailConfigService;
import jakarta.annotation.PostConstruct;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private MailConfigService mailConfigService;

    @Autowired
    private MailConfigRepository mailConfigRepository;

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Autowired
    private Environment environment;

    private static boolean isDevProfileActive;

    @PostConstruct
    private void isDevProfileActive() {
        // Check if "dev" is one of the active profiles
        for (String profile : environment.getActiveProfiles()) {
            if ("dev".equalsIgnoreCase(profile)) {
                isDevProfileActive = true;
                System.out.println("isDevProfileActive : "+isDevProfileActive);
                return ;
            }
        }
        isDevProfileActive = false;
        System.out.println("isDevProfileActive : "+isDevProfileActive);
    }

    public void sendmail(String from, String subject, String text, String to) {

        if (isDevProfileActive){
            to ="anurag.chauhan@kirtitec.com";
        }

        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        MailConfigEntity mailConfigEntity = mailConfigRepository.findByNameIgnoreCase(from)
                .orElseThrow(() -> new GeneralException("Configuration mail not found"));

        mailSender.setHost(mailConfigEntity.getServer()); // Use Office365 SMTP host
        mailSender.setPort((int)mailConfigEntity.getPort()); // Use STARTTLS port
        mailSender.setUsername(mailConfigEntity.getUserMail());
        mailSender.setPassword(mailConfigEntity.getPassword());

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
//        props.put("mail.smtp.connectiontimeout", "5000"); // 5 seconds
//        props.put("mail.smtp.timeout", "5000"); // 5 seconds
//        props.put("mail.smtp.writetimeout", "5000"); // 5 seconds

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            String fromMailConf = mailConfigEntity.getUserMail();
//            System.out.println("Config mail from -> " + fromMailConf);

            mimeMessageHelper.setTo(to);
            mimeMessageHelper.setFrom(fromMailConf);
            mimeMessageHelper.setSubject(subject);
            mimeMessageHelper.setText(text, true);

            mailSender.send(mimeMessage);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

    public void sendmail(String from, String subject, String text, String[] to) {

        if (isDevProfileActive){
            to = new String[]{"anurag.chauhan@kirtitec.com"};
        }

        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        MailConfigEntity mailConfigEntity = mailConfigRepository.findByNameIgnoreCase(from)
                .orElseThrow(() -> new GeneralException("Configuration mail not found"));

        mailSender.setHost(mailConfigEntity.getServer()); // Use Office365 SMTP host
        mailSender.setPort((int)mailConfigEntity.getPort()); // Use STARTTLS port
        mailSender.setUsername(mailConfigEntity.getUserMail());
        mailSender.setPassword(mailConfigEntity.getPassword());

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
//        props.put("mail.smtp.connectiontimeout", "5000"); // 5 seconds
//        props.put("mail.smtp.timeout", "5000"); // 5 seconds
//        props.put("mail.smtp.writetimeout", "5000"); // 5 seconds

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            String fromMailConf = mailConfigEntity.getUserMail();
//            System.out.println("Config mail from -> " + fromMailConf);

            mimeMessageHelper.setTo(to);
            mimeMessageHelper.setFrom(fromMailConf);
            mimeMessageHelper.setSubject(subject);
            mimeMessageHelper.setText(text, true);

            mailSender.send(mimeMessage);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
