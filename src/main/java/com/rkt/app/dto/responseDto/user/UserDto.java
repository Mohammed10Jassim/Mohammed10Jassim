package com.rkt.app.dto.responseDto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

    private long id;
    private String name;
    private String email;
    private List<String> roles;
    private String manager;
    private long managerId;
    private int status;
    private int age;
}
