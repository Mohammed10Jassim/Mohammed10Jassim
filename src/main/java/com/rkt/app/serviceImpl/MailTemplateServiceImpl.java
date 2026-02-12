package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.mailTemplate.MailTemplateDto;
import com.rkt.app.entity.MailTemplateEntity;
import com.rkt.app.exception.EmailAlreadyInUseException;
import com.rkt.app.repository.MailTemplateRepository;
import com.rkt.app.service.MailTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MailTemplateServiceImpl implements MailTemplateService {

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Override
    public void addNewTemplate(MailTemplateDto mailTemplateDto) {
        String name = mailTemplateDto.getName();

        if (mailTemplateRepository.existsByNameIgnoreCase(name)){
            throw new EmailAlreadyInUseException("Template is already exists");
        }
        MailTemplateEntity mailTemplateEntity = MailTemplateEntity
                .builder()
                .name(name)
                .subject(mailTemplateDto.getSubject())
                .content(mailTemplateDto.getContent())
                .toEmail(mailTemplateDto.getToEmail())
                .fromEmail(mailTemplateDto.getFromEmail())
                .cc(mailTemplateDto.getCc())
                .code(mailTemplateDto.getCode())
                .scheduler(mailTemplateDto.isScheduler())
                .build();

        mailTemplateRepository.save(mailTemplateEntity);
    }

    @Override
    public List<MailTemplateDto> getAllTemplate() {

        List<MailTemplateDto> mailTemplateDtos = new ArrayList<>();

        List<MailTemplateEntity> templateEntityList =mailTemplateRepository.findAll();
        for (MailTemplateEntity mailTemplateEntity:templateEntityList){
            MailTemplateDto mailTemplateDto = MailTemplateDto
                    .builder()
                    .id(mailTemplateEntity.getId())
                    .name(mailTemplateEntity.getName())
                    .subject(mailTemplateEntity.getSubject())
                    .content(mailTemplateEntity.getContent())
                    .toEmail(mailTemplateEntity.getToEmail())
                    .fromEmail(mailTemplateEntity.getFromEmail())
                    .cc(mailTemplateEntity.getCc())
                    .code(mailTemplateEntity.getCode())
                    .scheduler(mailTemplateEntity.isScheduler())
                    .build();
            mailTemplateDtos.add(mailTemplateDto);
        }

        return mailTemplateDtos;
    }

    @Override
    public void updateTemplate(MailTemplateDto mailTemplateDto) {

        long id = mailTemplateDto.getId();
        MailTemplateEntity mailTemplateEntity= mailTemplateRepository.findById(id)
                .orElseThrow(()-> new EmailAlreadyInUseException("Template doesn't exist"));

        mailTemplateEntity.setName(mailTemplateDto.getName());
        mailTemplateEntity.setSubject(mailTemplateDto.getSubject());
        mailTemplateEntity.setContent(mailTemplateDto.getContent());
        mailTemplateEntity.setToEmail(mailTemplateDto.getToEmail());
        mailTemplateEntity.setFromEmail(mailTemplateDto.getFromEmail());
        mailTemplateEntity.setCc(mailTemplateDto.getCc());
        mailTemplateEntity.setCode(mailTemplateDto.getCode());
        mailTemplateEntity.setScheduler(mailTemplateDto.isScheduler());

        mailTemplateRepository.save(mailTemplateEntity);
    }
}
