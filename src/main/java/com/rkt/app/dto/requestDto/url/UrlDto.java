package com.rkt.app.dto.requestDto.url;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UrlDto {
    private long id;
    @NotBlank(message = "Url must not be empty")
    private String url;
    private String type;
    private String username;
    private String password;
    private Boolean status;

}
