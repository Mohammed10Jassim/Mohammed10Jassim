package com.rkt.app.service;

import com.rkt.app.dto.requestDto.mailConfig.MailConfigDto;
import com.rkt.app.entity.MailConfigEntity;

import java.util.List;

public interface MailConfigService {
    public void addNewMail(MailConfigDto mailConfigDto);

    public List<MailConfigEntity> getAllMail();

    void updateConfigMail(MailConfigDto mailConfigDto);

    void deleteConfigMail(long id);
}
