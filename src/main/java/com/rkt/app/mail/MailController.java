package com.rkt.app.mail;


import com.rkt.app.dto.requestDto.mailTemplate.MailTemplateDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mailTest")
public class MailController {

    @Autowired
    private MailService mailService;

//    @PostMapping("/send")
//    public String sendmail(){
//        mailService.sendmail(String from,String subject,String text,String to);
//        return "Mail sent successfully....";
//    }
}
