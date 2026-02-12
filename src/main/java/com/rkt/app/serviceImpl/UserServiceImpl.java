package com.rkt.app.serviceImpl;

import com.rkt.app.convertor.OtpUtility;
import com.rkt.app.convertor.TaskExcelConvertor;
import com.rkt.app.convertor.UserConvertor;
import com.rkt.app.dto.requestDto.UserUpdateDto;
import com.rkt.app.dto.requestDto.user.UserDto;
import com.rkt.app.dto.responseDto.PaginationResponseDto;
import com.rkt.app.dto.responseDto.project.ProjectNameIdDto;
import com.rkt.app.dto.responseDto.user.UserFormStatusResponseDto;
import com.rkt.app.dto.responseDto.user.UserNameIdDto;
import com.rkt.app.entity.*;
import com.rkt.app.exception.EmailAlreadyInUseException;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.exception.RoleNotPresentException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.mail.MailService;
import com.rkt.app.repository.*;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.UserService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Autowired
    private MailService mailService;

    @Autowired
    private OtpUtility otpUtility;

    @Autowired
    private OtpRepository otpRepository;

    @Override
    public void createUser(UserDto userDto) {
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new EmailAlreadyInUseException("Email already exist");
        }

        List<String> roleList = userDto.getRole();
        if (roleList == null || roleList.size() == 0) {
            throw new RoleNotPresentException("Give At least one role");
        }
        Set<RolesEntity> roleSet = new HashSet<>();
        for (String role : roleList) {
            
            if (roleRepository.existsByRole(role)) {
                RolesEntity rolesEntity = roleRepository.findByRoleIgnoreCase(role)
                        .orElseThrow(() -> new RoleNotPresentException("Role does not present"));
                roleSet.add(rolesEntity);
            } else {
                throw new RoleNotPresentException("Given role is not available...");
            }
        }

        UserEntity userEntity = UserEntity.builder()
                .name(userDto.getName())
//                .code(userDto.getCode())
                .age(userDto.getAge())
                .email(userDto.getEmail())
                .setOfRoles(roleSet)
                .password(passwordEncoder.encode(userDto.getPassword()))
                .manager(userDto.getManager())
                .status(userDto.getStatus())
                .build();

        userRepository.save(userEntity);
    }

    @Override
    public List<UserNameIdDto> getAllUserNameId() {
        List<UserEntity> listOfAllUsers = userRepository.findAll();

        List<UserNameIdDto> userNameIdDtoList = new ArrayList<>();

        for (UserEntity userEntity : listOfAllUsers) {

            UserNameIdDto nidDto = UserNameIdDto.builder()
                    .userId(userEntity.getId())
                    .userName(userEntity.getName())
                    .build();

            userNameIdDtoList.add(nidDto);
        }
        return userNameIdDtoList;
    }

    @Override
    public List<ProjectNameIdDto> getAllProjectOfUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();

        long userId = customUserDetails.getUserId();

        UserEntity userEntity = userRepository.findById(userId).get();

        List<ProjectNameIdDto> list = userEntity.getProjectEntitySet().stream()
                .filter(Objects::nonNull)
                .filter(ProjectEntity::isActive)
                .map(
                        (projectEntity) -> ProjectNameIdDto.builder()
                                .projectId(projectEntity.getId())
                                .projectName(projectEntity.getProjectName())
                                .build()
                )
                .collect(Collectors.toList());

        list.add(0, ProjectNameIdDto.builder()
                .projectId(0)
                .projectName("No Project")
                .build()
        );

        return list;
    }

    @Override
    public PaginationResponseDto getUsersWithPagination(int pageNumber, int pageSize, String name) {

        Pageable p = PageRequest.of(pageNumber, pageSize);
        Page<UserEntity> page = null;
        if (name.equals("")) {
            page = userRepository.findAll(p);
        } else {
            page = userRepository.findByNameContainsIgnoreCase(name, p);
        }

        var listOfUsers = page.stream()
//                .map(UserConvertor::convertEntityToDto)
                .map((userEntity) -> {
                            String managerName = userRepository.getNameOfUser(userEntity.getManager());
                            long managerId = userEntity.getManager();
                            if (!StringUtils.hasText(managerName)) {
                                managerName = "NO MANAGER";
                            }
                            return UserConvertor.convertEntityToDto(userEntity, managerName, managerId);
                        }
                )
                .collect(Collectors.toList());


        return PaginationResponseDto.builder()
                .requiredList(listOfUsers)
                .currentPageItemsCount(listOfUsers.size())
                .totalPages(page.getTotalPages())
                .totalItemsCount(page.getTotalElements())
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .isLastPage(page.isLast())
                .build();
    }

    @Override
    public void updateUser(UserUpdateDto userUpdateDto) {
        long userId = userUpdateDto.getUserId();

        List<String> userRole = userUpdateDto.getUserRole();

        if (userRole == null || userRole.isEmpty()) {
            throw new RoleNotPresentException("Give atleast one role");
        }

        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotPresentException(String.format("User with userId : %s is not present", userId))
                );

        var setOfRoles = userRole.stream()
                .map(roleString -> roleRepository.findByRoleIgnoreCase(roleString)
                        .orElseThrow(() -> new RoleNotPresentException("Give atleast one role")))
                .collect(Collectors.toSet());

        userEntity.setName(userUpdateDto.getUserName());
        userEntity.setEmail(userUpdateDto.getUserMail());
        userEntity.setManager(userUpdateDto.getUserManager());
        userEntity.setSetOfRoles(setOfRoles);
        userEntity.setStatus(userUpdateDto.getStatus());

        userRepository.save(userEntity);
    }


    @Override
    public void changeUserPass(String pass) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
            CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
            long id = customUserDetails.getUserId();
            UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new UserNotPresentException("User is not exists"));
            userEntity.setPassword(passwordEncoder.encode(pass));

            userRepository.save(userEntity);

            MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(2000)
                    .orElseThrow(()-> new GeneralException("Mail Template not found"));

            String rawBody = mailTemplateEntity.getContent();

            String from = mailTemplateEntity.getFromEmail();
            String subject = mailTemplateEntity.getSubject();
            String text = String.format(rawBody,
                    userEntity.getName(),
                    "MANAGEMENT",
                    "Rishikirti Technologies Pvt. Ltd.");
            String to = userEntity.getEmail();

            mailService.sendmail(from,subject,text,to);
        }

    }

    @Override
    public void processExcel(MultipartFile excelFile) {
        try (InputStream inputStream = excelFile.getInputStream()) {
            XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
            XSSFSheet sheet = workbook.getSheetAt(0);

            List<UserEntity> userEntityList = new ArrayList<>();

            Iterator<Row> rowIterator = sheet.iterator();


            Set<RolesEntity> roleSet = new HashSet<>();
            RolesEntity rolesEntity = roleRepository.findByRoleIgnoreCase("USER")
                    .orElseThrow(() -> new RoleNotPresentException("Role does not present"));
            roleSet.add(rolesEntity);

            int count =0;

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();

                if (count==0){
                    count++;
                    continue;
                }
                if (userRepository.existsByEmail(row.getCell(2).getStringCellValue())) {
                    throw new EmailAlreadyInUseException("Email already exist");
                }


                UserEntity userEntity = UserEntity.builder()
                        .name(row.getCell(0).getStringCellValue())
                        .age((int) row.getCell(1).getNumericCellValue())
                        .email(row.getCell(2).getStringCellValue())
                        .setOfRoles(roleSet)
                        .password(passwordEncoder.encode(row.getCell(3).getStringCellValue()))
                        .manager(employeeRepository.findUserIdByEmp_id((long) row.getCell(4).getNumericCellValue()))
                        .status((int) row.getCell(6).getNumericCellValue())
                        .build();

                userEntityList.add(userEntity);

                DepartmentEntity departmentEntity = departmentRepository.findByDepartmentNameIgnoreCase(row.getCell(16).getStringCellValue())
                        .orElseThrow(() -> new GeneralException("Department not exists"));

                long phone = (long) row.getCell(12).getNumericCellValue();
                if (phone < 999999999) {
                    throw new GeneralException("Phone number must contain 10 digits");
                }

                if (employeeRepository.existsByEmpId((int) row.getCell(7).getNumericCellValue())) {
                    throw new GeneralException(String.format("Employee with %s Employee id is already exists", (int) row.getCell(7).getNumericCellValue()));
                }

                EmployeeEntity employeeEntity = EmployeeEntity.builder()
                        .empId((int) row.getCell(7).getNumericCellValue())
                        .name(row.getCell(0).getStringCellValue())
                        .type(row.getCell(8).getStringCellValue())
                        .gender(row.getCell(9).getStringCellValue())
                        .dob(row.getCell(10).getDateCellValue())
                        .address(row.getCell(11).getStringCellValue())
                        .mail(row.getCell(2).getStringCellValue())
                        .phone((long) row.getCell(12).getNumericCellValue())
                        .state(row.getCell(13).getStringCellValue())
                        .country(row.getCell(14).getStringCellValue())
                        .zipCode(Long.parseLong(row.getCell(15).getStringCellValue()))
                        .departmentEntity(departmentEntity)
                        .userEntity(userEntity)
                        .isManager(row.getCell(17).getNumericCellValue() == 1)
                        .build();

                employeeRepository.save(employeeEntity);
            }
            userRepository.saveAll(userEntityList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public ByteArrayInputStream downloadUserInfo() {
        List<Object[]> allUserInfo = userRepository.getAllUserInfo();

        if(allUserInfo.isEmpty()) {
            throw new GeneralException("NOTHING TO DOWNLOAD");
        }
        // *** CONVERT THE DATA TO EXCEL SHEET *****
        // and store it in a byteArrayInputStream....
        return TaskExcelConvertor.userDataToExcel(allUserInfo);
    }

    @Override
    public void forgetUserPass(String mail, String otp) {
        final String NUMBERS = "0123456789abcdefghijklmnopQRSTUVWXYZABCDE!@$%^&*()_+<>";
        final Random random = new Random();
        StringBuilder password = new StringBuilder();

            for (int i = 0; i < 8; i++) {
                int index = random.nextInt(NUMBERS.length());
                password.append(NUMBERS.charAt(index));
            }

        String newPass =  password.toString();

        if (!userRepository.existsByEmail(mail)){
            throw new GeneralException("Email not found");
        }
        UserEntity userEntity = userRepository.findByEmail(mail);

        OtpEntity otpEntity = otpRepository.findByUserEntity(userEntity)
                .orElseThrow(() -> new GeneralException("OTP not found"));

        if (!otpEntity.getOtp().equalsIgnoreCase(otp)){
            throw new GeneralException("OTP Invalid");
        }

        if (System.currentTimeMillis()-otpEntity.getGeneratedAt()>5*60*1000){
            throw new GeneralException("OTP Expired");
        }

        userEntity.setPassword(passwordEncoder.encode(newPass));
        userRepository.save(userEntity);

        mailService.sendmail("timesheet",
                "New password for Timesheet portal",
                String.format("""
                              Dear %s,
                              Your new password is :  %s""",
                        userEntity.getName(),newPass),
                userEntity.getEmail());

        otpRepository.delete(otpEntity);
    }

    @Override
    public void generateOtp(String mail) {
        UserEntity userEntity = userRepository.findByEmail(mail);
        if (userEntity==null){
            throw new GeneralException("Email not found");
        }
        String otp = otpUtility.OtpGenerator(userEntity);

        mailService.sendmail("timesheet",
                "OTP for reset Timesheet Portal password",
                String.format("Your One Time Password is %s \nValid for 5 minutes",otp),
                userEntity.getEmail());
    }

    @Override
    public Object getUserInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();

        long id =  customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));

        long managerId = userEntity.getManager();
        String managerName = "";
        if (managerId == 0) {
            managerName = "NO MANAGER";
        }
        else {
             managerName = userRepository.getNameOfUser(userEntity.getManager());
        }

        Map<String,String> responseMap = new HashMap<>();
        responseMap.put("email" , customUserDetails.getUsername());
//        responseMap.put("Role",)
        responseMap.put("role", customUserDetails.getUserRole().toString());
        responseMap.put("manager",managerName);

        return responseMap;
    }

    @Override
    public UserEntity getUserByToken(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        long userId = customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(userId).get();
        return userEntity;
    }

    @Override
    public List<UserFormStatusResponseDto> getUsersByFormFilled(Boolean formFilled)
    {
        boolean filter = formFilled!=null && formFilled;

        List<Object[]> rows =
                userRepository.findUsersWithFormFilled(filter);

        return rows.stream()
                .map(r -> UserFormStatusResponseDto.builder()
                        .id(((Number) r[0]).longValue())
                        .employeeCode(((Number) r[1]).longValue())
                        .name((String) r[2])
                        .email((String) r[3])
                        .managerName((String) r[4])
                        .status(((Number) r[5]).intValue())
                        .build())
                .toList();

    }

}