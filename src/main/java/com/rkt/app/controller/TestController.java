package com.rkt.app.controller;

import com.rkt.app.mail.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/check")
public class TestController {

    @Autowired
    public MailService mailService;

    @GetMapping("/test")
    public void test(){
        mailService.sendmail("timesheet",
                "Test hitted",
                "Test Hitted",
                "anurag.chauhan@kirtitec.com");
    }
}
