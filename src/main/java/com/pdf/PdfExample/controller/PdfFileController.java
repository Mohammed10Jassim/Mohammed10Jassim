package com.pdf.PdfExample.controller;

import com.pdf.PdfExample.entity.PdfFile;
import com.pdf.PdfExample.service.PdfFileService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/pdf")
public class PdfFileController {

    private final PdfFileService service;

    public PdfFileController(PdfFileService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadPdf(@RequestParam("file") MultipartFile file) throws Exception {
        PdfFile saved = service.savePdf(file);
        return ResponseEntity.ok("File uploaded with ID: " + saved.getId());
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long id) {
        PdfFile pdf = service.getPdf(id);

        return ResponseEntity.status(HttpStatus.OK)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + pdf.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(pdf.getData().length)
                .body(pdf.getData());
    }


}
