package com.rkt.app.dto.requestDto.mailTemplate;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MailTemplateDto {
//    private String subject2 = "Request for Asset";
//    private String message = "Demo message text";


    private Long id;
    private String name;
    @NotBlank(message = "subject cannot be null")
    private String subject;
    @NotBlank(message = "content cannot be null")
    private String content;
    private String fromEmail;
//    @NotBlank(message = "email cannot be null")
    private String toEmail;
    private long code;
    private String cc;
    private boolean scheduler;
}
