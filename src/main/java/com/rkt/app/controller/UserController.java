package com.rkt.app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rkt.app.dto.requestDto.UserUpdateDto;
import com.rkt.app.dto.requestDto.user.LoginDto;
import com.rkt.app.dto.requestDto.user.RefreshTokenDto;
import com.rkt.app.dto.requestDto.user.UserDto;
import com.rkt.app.dto.responseDto.user.LoginResponseDto;
import com.rkt.app.exception.EmailAlreadyInUseException;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.security.JwtTokenGenerator;
import com.rkt.app.service.RefreshTokenService;
import com.rkt.app.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.security.Principal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtTokenGenerator jwtTokenGenerator;

    @Autowired
    private RefreshTokenService refreshTokenService;

    //============================ admin will use these apis ============================

    @PostMapping("/signup")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createUser(@Valid @RequestBody()UserDto userDto) throws EmailAlreadyInUseException {

        userService.createUser(userDto);

        return ResponseEntity.ok("user created.");

    }

    @PostMapping("/upload-user-excel")
    public ResponseEntity<String> uploadExcel(@RequestParam("file") MultipartFile excelFile) {
        userService.processExcel(excelFile);
        return ResponseEntity.ok("Excel file uploaded and processed successfully.");
    }

    @GetMapping("/get-all")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllUserNameIdDto(){
        return ResponseEntity.ok(userService.getAllUserNameId());
    }

    @GetMapping("/get-with-pagination")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getUserWithPagination(@RequestParam(value = "pageNumber",defaultValue = "0") int pageNumber,
                                                   @RequestParam(value = "pageSize",defaultValue = "10") int pageSize,
                                                    @RequestParam(value="name")String name ) {

        return ResponseEntity.ok(userService.getUsersWithPagination(pageNumber,pageSize,name));

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody()LoginDto loginDto) {
        Authentication authentication = null;
        try {
            authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken
                            (
                                    loginDto.getEmail(),
                                    loginDto.getPassword()
                            )
                    );

            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (AuthenticationException ex) {
                if(ex instanceof DisabledException) {
                    throw ex;
                }
            return new ResponseEntity<> (Map.of("errorMessage","Wrong Credentials."), HttpStatusCode.valueOf(401));
        }

        String accessToken = jwtTokenGenerator.generateToken(loginDto.getEmail());
        String refreshToken = refreshTokenService.createRefreshToken(loginDto.getEmail());


        LoginResponseDto loginResponseDto = LoginResponseDto.builder()
                .accessToken(accessToken)
                .token(refreshToken)
                .build();

        return new ResponseEntity<>(loginResponseDto, HttpStatus.OK);
    }


    @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(@RequestBody()RefreshTokenDto refreshTokenDto) {

        String accessToken = refreshTokenService.getAccessTokenFromRefreshToken(refreshTokenDto.getToken());

        LoginResponseDto loginResponseDto = LoginResponseDto.builder()
                .accessToken(accessToken)
                .token(refreshTokenDto.getToken())
                .build();

        return ResponseEntity.ok(loginResponseDto);
    }

    @GetMapping("/info")
    public ResponseEntity<?> getUserInfo() {
        return ResponseEntity.ok(userService.getUserInfo());
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//
//        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
//
//        String managerName = userRepository.getNameOfUser(userEntity.getManager());
//        long managerId = userEntity.getManager();
//        if (!StringUtils.hasText(managerName)) {
//            managerName = "NO MANAGER";
//        }
//
//        Map<String,String> responseMap = new HashMap<>();
//        responseMap.put("email" , userDetails.getUsername());
////        responseMap.put("Role",)
//        responseMap.put("role", userDetails.getUserRole().toString());
//
//        return ResponseEntity.ok(responseMap);
    }

    @GetMapping("/get-projects")
    public ResponseEntity<?> getAllProjectOfUser() {
        return ResponseEntity.ok(userService.getAllProjectOfUser());
    }

    @PutMapping("/update-user")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateUser(@RequestBody() UserUpdateDto userUpdateDto){
        userService.updateUser(userUpdateDto);
        return ResponseEntity.ok("User Updated ...");

    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changeUserPass(@RequestParam("pass") String pass){
        userService.changeUserPass(pass);
        return ResponseEntity.ok("New password successfully send to your mail");
    }

    @PostMapping("/forget-password")
    public ResponseEntity<?> forgetUserPass(@RequestParam("mail") String mail , @RequestParam("otp") String otp){
        userService.forgetUserPass(mail,otp);
        return ResponseEntity.ok("Password sent to your registered mail");
    }

    @GetMapping("/generate-otp")
    public ResponseEntity<?> generateOtp(@RequestParam("mail") String mail){
        userService.generateOtp(mail);
        return ResponseEntity.ok("OTP send successfully");
    }


    @GetMapping("/download-user-excel")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> downloadUserExcel() {
        ByteArrayInputStream data = userService.downloadUserInfo();

        InputStreamResource file = new InputStreamResource(data);
        String fileName = "userInfo.xlsx";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=" + fileName)
                .contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(file);
    }
}

