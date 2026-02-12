package com.rkt.app.dto.requestDto.mailConfig;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MailConfigDto {
    private long id;
    @NotBlank(message = "name cannot be null")
    private String name;

    @NotBlank(message = "email cannot be null")
    @Email(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")
    private String userMail;
    @NotBlank(message = "password cannot be null")
    private String password;
    @NotBlank(message = "server cannot be null")
    private String server;
    @Min(1)
    private long port;

}
