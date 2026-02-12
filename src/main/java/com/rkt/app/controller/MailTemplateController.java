package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.mailTemplate.MailTemplateDto;
import com.rkt.app.service.MailTemplateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mail-template")
public class MailTemplateController {
    @Autowired
    private MailTemplateService mailTemplateService;

    @PostMapping("/add-template")
    public ResponseEntity<?> addNewTemplate(@Valid @RequestBody()MailTemplateDto mailTemplateDto){
        mailTemplateService.addNewTemplate(mailTemplateDto);
        return ResponseEntity.ok("Template added");
    }


    @GetMapping("/get-all")
    public ResponseEntity<?> getAllTemplate(){
        return ResponseEntity.ok(mailTemplateService.getAllTemplate());
    }

    @PutMapping("/update-template")
    public ResponseEntity<?> updateTemplate(@Valid @RequestBody() MailTemplateDto mailTemplateDto){
        mailTemplateService.updateTemplate(mailTemplateDto);
        return ResponseEntity.ok("Template Updated...");
    }
}
