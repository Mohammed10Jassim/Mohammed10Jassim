package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.mailConfig.MailConfigDto;
import com.rkt.app.entity.MailConfigEntity;
import com.rkt.app.exception.EmailAlreadyInUseException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.repository.MailConfigRepository;
import com.rkt.app.service.MailConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MailConfigServiceImpl implements MailConfigService {

    @Autowired
    private MailConfigRepository mailConfigRepository;


    @Override
    public void addNewMail(MailConfigDto mailConfigDto) {
        if (mailConfigRepository.existsByUserMail(mailConfigDto.getUserMail())){
            throw new EmailAlreadyInUseException("This mail is already exists");
        }
        MailConfigEntity mailConfigEntity = MailConfigEntity
                .builder()
                .userMail(mailConfigDto.getUserMail())
                .name(mailConfigDto.getName())
                .password(mailConfigDto.getPassword())
                .port(mailConfigDto.getPort())
                .server(mailConfigDto.getServer())
                .build();

        mailConfigRepository.save(mailConfigEntity);
    }

    @Override
    public List<MailConfigEntity> getAllMail() {
        return  mailConfigRepository.findAll();
    }

    @Override
    public void updateConfigMail(MailConfigDto mailConfigDto) {
        long id = mailConfigDto.getId();

        MailConfigEntity mailConfigEntity = mailConfigRepository.findById(id)
                .orElseThrow(()-> new UserNotPresentException("User not exist"));

        mailConfigEntity.setName(mailConfigDto.getName());
        mailConfigEntity.setUserMail(mailConfigDto.getUserMail());
        mailConfigEntity.setPassword(mailConfigDto.getPassword());
        mailConfigEntity.setPort(mailConfigDto.getPort());
        mailConfigEntity.setServer(mailConfigDto.getServer());

        mailConfigRepository.save(mailConfigEntity);
    }

    @Override
    public void deleteConfigMail(long id) {
        MailConfigEntity mailConfigEntity = mailConfigRepository.findById(id)
                .orElseThrow(()-> new EmailAlreadyInUseException("Record doesn't exist"));

        mailConfigRepository.deleteById(id);
    }
}
