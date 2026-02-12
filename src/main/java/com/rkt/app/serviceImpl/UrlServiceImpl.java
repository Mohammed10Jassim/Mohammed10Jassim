package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.url.UrlDto;
import com.rkt.app.entity.UrlEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.UrlRepository;
import com.rkt.app.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UrlServiceImpl implements UrlService {

    @Autowired
    private UrlRepository urlRepository;

    @Override
    public void addNewUrl(UrlDto urlDto) {
        UrlEntity urlEntity = UrlEntity
                .builder()
                .type(urlDto.getType())
                .url(urlDto.getUrl())
                .username(urlDto.getUsername())
                .password(urlDto.getPassword())
                .status(urlDto.getStatus())
                .build();

        urlRepository.save(urlEntity);
    }

    @Override
    public void updateUrl(UrlDto urlDto) {
        long id = urlDto.getId();

        UrlEntity urlEntity = urlRepository.findById(id)
                .orElseThrow(()-> new GeneralException("Record not exists"));

        urlEntity.setUrl(urlDto.getUrl());
        urlEntity.setType(urlDto.getType());
        urlEntity.setUsername(urlDto.getUsername());
        urlEntity.setPassword(urlDto.getPassword());
        urlEntity.setStatus(urlDto.getStatus());
    }

    @Override
    public List<?> getAllUrl(int status) {
        List<UrlDto> urlDtoList = new ArrayList<>();
        if(status==1){
            List<UrlEntity> urlEntities = urlRepository.findAllByStatus();

            for (UrlEntity urlEntity:urlEntities){
                UrlDto urlDto = UrlDto
                        .builder()
                        .id(urlEntity.getId())
                        .url(urlEntity.getUrl())
                        .username(urlEntity.getUsername())
                        .password(urlEntity.getPassword())
                        .type(urlEntity.getType())
                        .status(urlEntity.getStatus())
                        .build();

                urlDtoList.add(urlDto);
            }

        }else {
            List<UrlEntity> urlEntities = urlRepository.findAll();

            for (UrlEntity urlEntity:urlEntities){
                UrlDto urlDto = UrlDto
                        .builder()
                        .id(urlEntity.getId())
                        .url(urlEntity.getUrl())
                        .username(urlEntity.getUsername())
                        .password(urlEntity.getPassword())
                        .type(urlEntity.getType())
                        .status(urlEntity.getStatus())
                        .build();

                urlDtoList.add(urlDto);
            }
        }
        return urlDtoList;
    }
}
