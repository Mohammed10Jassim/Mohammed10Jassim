package com.rkt.app.security;

import com.rkt.app.entity.RolesEntity;
import com.rkt.app.entity.UserEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

public class CustomUserDetails implements UserDetails {

    private final UserEntity userEntity;

    public CustomUserDetails(UserEntity userEntity) {
        this.userEntity = userEntity;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {


        Set<RolesEntity> setOfRoles = userEntity.getSetOfRoles();

        List<SimpleGrantedAuthority> grantList = new ArrayList<>();

        for (RolesEntity role:setOfRoles
             ) {
            SimpleGrantedAuthority sga = new SimpleGrantedAuthority("ROLE_"+role.getRole());
            grantList.add(sga);
        }

        return grantList;
    }

    @Override
    public String getPassword() {
        return userEntity.getPassword();
    }

    @Override
    public String getUsername() {
        return userEntity.getEmail();
    }
    public Long getUserId() {
        return userEntity.getId();
    }

//    public UserEntity getUserEntity() {
//        return userEntity;
//    }
    public List<String> getUserRole() {
        return userEntity.getSetOfRoles().stream()
                .map(rolesEntity -> rolesEntity.getRole())
                .toList()
                ;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {

        return userEntity.getStatus()==1;
    }
}
