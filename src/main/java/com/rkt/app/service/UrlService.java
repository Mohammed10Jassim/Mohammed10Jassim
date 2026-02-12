package com.rkt.app.service;

import com.rkt.app.dto.requestDto.url.UrlDto;

import java.util.List;

public interface UrlService {
    void addNewUrl(UrlDto urlDto);

    void updateUrl(UrlDto urlDto);

    List<?> getAllUrl(int status);
}
