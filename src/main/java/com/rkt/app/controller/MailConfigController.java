package com.rkt.app.controller;


import com.rkt.app.dto.requestDto.mailConfig.MailConfigDto;
import com.rkt.app.service.MailConfigService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/configMail")
public class MailConfigController {

    @Autowired
    private MailConfigService mailConfigService;

    @PostMapping("/add-mail")
    public ResponseEntity<?> addNewConfigMail(@Valid @RequestBody() MailConfigDto mailConfigDto){
        mailConfigService.addNewMail(mailConfigDto);
        return ResponseEntity.ok("Mail added successfully");
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllMail(){
        return ResponseEntity.ok(mailConfigService.getAllMail());
    }
    
    @PutMapping("/update-mail")
    public ResponseEntity<?> updateConfigMail(@Valid @RequestBody() MailConfigDto mailConfigDto){
        System.out.println(mailConfigDto);
        mailConfigService.updateConfigMail(mailConfigDto);
        return ResponseEntity.ok("Config mail updated successfully");
    }

    @DeleteMapping("/delete-mail")
    public ResponseEntity<?> deleteConfigMail(@RequestParam("id") long id){
        mailConfigService.deleteConfigMail(id);
        return ResponseEntity.ok("Config mail deleted successfully");

    }
}
