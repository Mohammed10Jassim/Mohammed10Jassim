package com.rkt.app.service;

import com.rkt.app.dto.requestDto.mailTemplate.MailTemplateDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface MailTemplateService {
    void addNewTemplate(MailTemplateDto mailTemplateDto);

    List<?> getAllTemplate();

    void updateTemplate(MailTemplateDto mailTemplateDto);
}
