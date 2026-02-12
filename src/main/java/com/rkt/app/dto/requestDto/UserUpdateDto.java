package com.rkt.app.dto.requestDto;

import com.rkt.app.entity.RolesEntity;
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
public class UserUpdateDto {
    private long userId;
    private String userName;
    private String userMail;
    private long userManager;
    private List<String> userRole;
    private int status;
}

