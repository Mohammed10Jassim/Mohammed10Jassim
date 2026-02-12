package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.role.RoleDto;
import com.rkt.app.dto.responseDto.role.ManagerNameIdDto;
import com.rkt.app.dto.responseDto.role.RoleResponseDto;
import com.rkt.app.entity.RolesEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.RoleAlreadyExistsException;
import com.rkt.app.exception.RoleNotPresentException;
import com.rkt.app.repository.RoleRepository;
import com.rkt.app.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void addNewRole(RoleDto roleDto) {
        String role= roleDto.getRole().toUpperCase();

        if (roleRepository.existsByRole(role)){
            throw new RoleAlreadyExistsException("This role is already exists");
        }

        RolesEntity rolesEntity = RolesEntity.builder()
                .role(role)
                .roleDescription(roleDto.getDescription())
                .build();

        roleRepository.save(rolesEntity);
    }

    @Override
    public List<RoleResponseDto> getAllRoles() {
        List<RolesEntity> listOfAllRoles = roleRepository.findAll();

        List<RoleResponseDto> roleDtoList= new ArrayList<>();

        for (RolesEntity rolesEntity: listOfAllRoles) {

            RoleResponseDto roleResponseDto = RoleResponseDto
                    .builder()
                    .id(rolesEntity.getRoleId())
                    .role(rolesEntity.getRole())
                    .description(rolesEntity.getRoleDescription())
                    .build();

            roleDtoList.add(roleResponseDto);
        }
        return roleDtoList;
    }

    @Override
    public List<ManagerNameIdDto> getAllUserListByRole(String role) {
        RolesEntity rolesEntity = roleRepository.findByRole(role);
        Set<UserEntity> setOfUser = rolesEntity.getSetOfUsers();

        List<ManagerNameIdDto> managerNameId = new ArrayList<>();
        for (UserEntity data:setOfUser) {
            ManagerNameIdDto managerNameIdDto = ManagerNameIdDto
                    .builder()
                    .id(data.getId())
                    .name(data.getName())
                    .build();
            managerNameId.add(managerNameIdDto);
        }
        return managerNameId;
    }

    @Override
    @Transactional
    public void deleteRole(long roleId) {

        RolesEntity rolesEntity = roleRepository.findByRoleId(roleId).orElseThrow(
                ()-> new RoleNotPresentException("Role with this id doesn't exist")
        );

        Set<UserEntity> setOfUsers = rolesEntity.getSetOfUsers();
        if (setOfUsers.isEmpty()){
            roleRepository.deleteByRoleId(roleId);
            return;
        }

        throw new RoleNotPresentException("Role can not be deleted :assigned to user");
    }

    @Override
    public void updateRole(RoleResponseDto roleResponseDto) {
        long roleId = roleResponseDto.getId();

        RolesEntity rolesEntity = roleRepository.findByRoleId(roleId)
                .orElseThrow(()-> new RoleNotPresentException("Role with this id is not present"));

        rolesEntity.setRole(roleResponseDto.getRole());
        rolesEntity.setRoleDescription(roleResponseDto.getDescription());

        roleRepository.save(rolesEntity);
    }

    @Override
    @Transactional
    public void deleteAllRoleById(List<Integer> listOfId) {
        if (listOfId.isEmpty()){
            throw new RoleNotPresentException("Please Select atleast one role...");
        }

        for (long id:listOfId){
            RolesEntity rolesEntity = roleRepository.findByRoleId(id).orElseThrow(
                    ()-> new RoleNotPresentException("Role with this id doesn't exist...")
            );

            Set<UserEntity> setOfUsers = rolesEntity.getSetOfUsers();

            System.out.println(setOfUsers);
            if (setOfUsers.isEmpty()){
                roleRepository.deleteByRoleId(id);
            }
            else {
                throw new RoleNotPresentException("Role can not be deleted :assigned to user");
            }
        }
    }
}
