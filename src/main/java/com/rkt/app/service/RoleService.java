package com.rkt.app.service;

import com.rkt.app.dto.requestDto.role.RoleDto;
import com.rkt.app.dto.responseDto.role.ManagerNameIdDto;
import com.rkt.app.dto.responseDto.role.RoleResponseDto;

import java.util.List;

public interface RoleService {
    public void addNewRole(RoleDto roleDto);

    public List<?> getAllRoles();

    public List<ManagerNameIdDto> getAllUserListByRole(String role);

    void deleteRole(long roleId);

    public void updateRole(RoleResponseDto roleResponseDto);

    void deleteAllRoleById(List<Integer> listOfId);
}
