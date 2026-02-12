package com.rkt.app.service;

import com.rkt.app.dto.requestDto.UserUpdateDto;
import com.rkt.app.dto.requestDto.user.UserDto;
import com.rkt.app.dto.responseDto.PaginationResponseDto;
import com.rkt.app.dto.responseDto.project.ProjectNameIdDto;
import com.rkt.app.dto.responseDto.user.UserFormStatusResponseDto;
import com.rkt.app.dto.responseDto.user.UserNameIdDto;
import com.rkt.app.entity.UserEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface UserService {

    void createUser(UserDto userDto) ;

    List<UserNameIdDto> getAllUserNameId();

    List<ProjectNameIdDto> getAllProjectOfUser();

    PaginationResponseDto getUsersWithPagination(int pageNumber, int pageSize, String name);

//    List<com.rkt.app.dto.responseDto.user.UserDto> searchUserByName(String name);

    public void updateUser(UserUpdateDto userUpdateDto);

    void changeUserPass(String pass);

    void processExcel(MultipartFile excelFile);

    ByteArrayInputStream downloadUserInfo();

    void forgetUserPass(String mail, String otp);

    void generateOtp(String mail);

    Object getUserInfo();

    UserEntity getUserByToken();

    List<UserFormStatusResponseDto> getUsersByFormFilled(Boolean formFilled);

//    List<?> getAllRolesOfUser();
//
//    List<UserNameIdDto> getAllManagerNameId();
}
