package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.url.UrlDto;
import com.rkt.app.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/url")
public class UrlController {
    @Autowired
    private UrlService urlService;

    @PostMapping("/add-url")
    public ResponseEntity<?> addNewUrl(@Valid @RequestBody() UrlDto urlDto){
        urlService.addNewUrl(urlDto);
        return ResponseEntity.ok("URL Added");
    }

    @PutMapping("/update-url")
    public ResponseEntity<?> updateUrl(@Valid @RequestBody() UrlDto urlDto){
        urlService.updateUrl(urlDto);
        return ResponseEntity.ok("URL Updated");
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllUrl(@RequestParam(required = false,
            name = "status",
            defaultValue = "0")int status){
        return ResponseEntity.ok(urlService.getAllUrl(status));
    }
}
