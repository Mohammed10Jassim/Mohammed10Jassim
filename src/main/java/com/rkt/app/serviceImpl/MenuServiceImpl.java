package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.MenuDto;
import com.rkt.app.dto.responseDto.MenuParentIdTitleDto;
import com.rkt.app.entity.MenuChildEntity;
import com.rkt.app.entity.MenuParentEntity;
import com.rkt.app.entity.RolesEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.MenuNotPresentException;
import com.rkt.app.exception.RoleNotPresentException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.repository.MenuChildRepository;
import com.rkt.app.repository.MenuParentRepository;
import com.rkt.app.repository.RoleRepository;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuParentRepository menuParentRepository;
    @Autowired
    private MenuChildRepository menuChildRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void addMenu(MenuDto menuDto) {
        long parentId = menuDto.getParentId();
        List<String> roleList = menuDto.getRoleList();

        if(roleList == null || roleList.size() ==0) {
            throw new RoleNotPresentException("Give At least one role");
        }
        Set<RolesEntity> roleSet = new HashSet<>();

        for (String role : roleList) {
//            role = userDto.getRole().toUpperCase();
            if (roleRepository.existsByRole(role)) {
                RolesEntity rolesEntity = roleRepository.findByRoleIgnoreCase(role)
                        .orElseThrow(()-> new RoleNotPresentException("Role does not present"));
                roleSet.add(rolesEntity);
            } else {
                throw new RoleNotPresentException("Given role is not available...");
            }
        }
        // for Menu parent...
        if(parentId == 0) {
            MenuParentEntity menuParentEntity = MenuParentEntity.builder()
                    .title(menuDto.getTitle())
                    .path(menuDto.getPath())
                    .icon(menuDto.getIcon())
                    .setOfRoles(roleSet)
                    .build();

            menuParentRepository.save(menuParentEntity);
            return;
        }

        // if request is for child ....

        var parentMenu = menuParentRepository.findById(parentId).orElseThrow(()->new MenuNotPresentException("parent menu not present"));

        MenuChildEntity childMenu = MenuChildEntity.builder()
                .title(menuDto.getTitle())
                .path(menuDto.getPath())
                .icon(menuDto.getIcon())
                .parentMenu(parentMenu)
                .setOfRoles(roleSet)
                .build();

        menuChildRepository.save(childMenu);
    }

    @Override
    public List<MenuParentEntity> getAllMenu() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long id =  customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));

        List<String> listOfRoles = userEntity.getSetOfRoles().stream()
                .map(RolesEntity::getRole)
                .collect(Collectors.toList());

//        return menuParentRepository.findAll();
        return null;
    }

    @Override
    public List<MenuParentIdTitleDto> getAllParentMenuId() {
        return menuParentRepository.findAll().stream()
                .filter(Objects::nonNull)
                .map(
                        (menuParentEntity)-> MenuParentIdTitleDto.builder()
                                .parentId(menuParentEntity.getId())
                                .title(menuParentEntity.getTitle())
                                .build()
                )
                .collect(Collectors.toList());
    }

    @Override
    public void deleteParentMenu(long parentId) {
        menuParentRepository.deleteById(parentId);
    }

    @Override
    public void deleteChildMenu(long childId) {
        menuChildRepository.deleteById(childId);
    }


}
