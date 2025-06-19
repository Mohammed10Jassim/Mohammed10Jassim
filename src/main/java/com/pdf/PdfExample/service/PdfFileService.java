package com.pdf.PdfExample.service;


import com.pdf.PdfExample.entity.PdfFile;
import com.pdf.PdfExample.entity.repository.PdfFileRepository;
import com.pdf.PdfExample.exception.PdfNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;


@Service
public class PdfFileService {

    private final PdfFileRepository repository;

    public PdfFileService(PdfFileRepository repository) {
        this.repository = repository;
    }


    public PdfFile savePdf(MultipartFile file) throws IOException {
        PdfFile pdf = new PdfFile();
        pdf.setFileName(file.getOriginalFilename());

        // Read into byte array with buffering
        try (InputStream inputStream = file.getInputStream()) {
            pdf.setData(inputStream.readAllBytes()); // fast for small-medium files
        }

        return repository.save(pdf);
    }


    public PdfFile getPdf(Long id) {
        return repository.findById(id).orElseThrow(()-> new PdfNotFoundException("Pdf not found with the ID: "+id));
    }
}
