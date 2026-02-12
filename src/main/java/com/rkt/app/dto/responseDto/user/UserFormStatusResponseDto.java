package com.rkt.app.dto.responseDto.user;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserFormStatusResponseDto {

    private Long id;
    private Long employeeCode;
    private String name;
    private String email;
    private String managerName;
    private Integer status;
}
