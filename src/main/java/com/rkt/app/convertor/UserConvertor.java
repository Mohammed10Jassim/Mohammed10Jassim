package com.rkt.app.convertor;

import com.rkt.app.dto.responseDto.user.UserDto;
import com.rkt.app.dto.responseDto.user.UserNameIdDto;
import com.rkt.app.entity.RolesEntity;
import com.rkt.app.entity.UserEntity;
import lombok.experimental.UtilityClass;

import java.util.stream.Collectors;

@UtilityClass
public class UserConvertor {

    public static UserDto convertEntityToDto(UserEntity userEntity,String managerName,long managerID) {
        var roles = userEntity.getSetOfRoles().stream()
                .map(RolesEntity::getRole)
                .collect(Collectors.toList());

        return UserDto.builder()
                .id(userEntity.getId())
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                .manager(managerName)
                .roles(roles)
                .managerId(managerID)
                .status(userEntity.getStatus())
                .age(userEntity.getAge())
                .build();
    }

    public static UserNameIdDto convertEntityToUserNameIdDTo(UserEntity userEntity) {
        return UserNameIdDto.builder()
                .userName(userEntity.getName())
                .userId(userEntity.getId())
                .build();
    }
}
