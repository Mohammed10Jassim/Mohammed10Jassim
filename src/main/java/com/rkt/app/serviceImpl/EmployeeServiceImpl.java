package com.rkt.app.serviceImpl;

import com.rkt.app.advice.FileUtils;
import com.rkt.app.dto.requestDto.employee.EmployeeDto;
import com.rkt.app.dto.requestDto.employee.EmployeeNameIdDto;
import com.rkt.app.entity.DepartmentEntity;
import com.rkt.app.entity.EmployeeEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.DepartmentRepository;
import com.rkt.app.repository.EmployeeRepository;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void addNewEmployee(EmployeeDto employeeDto) {

//        DepartmentEntity departmentEntity = departmentRepository.findByManager_Id(employeeDto.getManagerId())
        DepartmentEntity departmentEntity = departmentRepository.findByDepartmentNameIgnoreCase(employeeDto.getDepartment())
                .orElseThrow(() -> new GeneralException("Department not exists"));

        UserEntity userEntity = userRepository.findById(employeeDto.getUserId())
                .orElseThrow(() -> new GeneralException("User not exists"));

        long phone = employeeDto.getPhone();
        if (phone < 999999999) {
            throw new GeneralException("Phone number must contain 10 digits");
        }

        if (employeeRepository.existsByEmpId(employeeDto.getEmpId())) {
            throw new GeneralException(String.format("Employee with %s Employee id is already exists", employeeDto.getEmpId()));
        }

        EmployeeEntity employeeEntity = null;
        try {
            employeeEntity = EmployeeEntity
                    .builder()
                    .empId(employeeDto.getEmpId())
                    .name(employeeDto.getName())
                    .type(employeeDto.getType())
                    .gender(employeeDto.getGender())
                    .dob(employeeDto.getDob())
                    .address(employeeDto.getAddress())
                    .mail(employeeDto.getMail())
                    .phone(employeeDto.getPhone())
                    .state(employeeDto.getState())
                    .country(employeeDto.getCountry())
                    .zipCode(employeeDto.getZipCode())
                    .departmentEntity(departmentEntity)
                    .userEntity(userEntity)
                    .isManager(employeeDto.isManager())
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        employeeRepository.save(employeeEntity);
    }

    @Override
    public List<?> getAllEmployee(int manager) {
        List<EmployeeDto> employeeDtoList = new ArrayList<>();
        if (manager == 1) {


            List<EmployeeEntity> employeeEntities = employeeRepository.findAllByIsManager();

            for (EmployeeEntity employeeEntity : employeeEntities) {
                EmployeeDto employeeDto = EmployeeDto
                        .builder()
                        .code(employeeEntity.getCode())
                        .empId(employeeEntity.getEmpId())
                        .name(employeeEntity.getName())
                        .type(employeeEntity.getType())
                        .gender(employeeEntity.getGender())
                        .dob(employeeEntity.getDob())
                        .mail(employeeEntity.getMail())
                        .phone(employeeEntity.getPhone())
                        .address(employeeEntity.getAddress())
                        .state(employeeEntity.getState())
                        .country(employeeEntity.getCountry())
                        .zipCode(employeeEntity.getZipCode())
                        .department(employeeEntity.getDepartmentEntity().getDepartmentName())
                        .userId(employeeEntity.getUserEntity().getId())
                        .managerId(employeeEntity.getUserEntity().getManager())
                        .managerName(userRepository.getNameOfUser(employeeEntity.getUserEntity().getManager()))
                        .manager(employeeEntity.isManager())
                        .build();

                employeeDtoList.add(employeeDto);
            }

        } else {

            List<EmployeeEntity> employeeEntities = employeeRepository.findAll();

            for (EmployeeEntity employeeEntity : employeeEntities) {
                EmployeeDto employeeDto = EmployeeDto
                        .builder()
                        .code(employeeEntity.getCode())
                        .empId(employeeEntity.getEmpId())
                        .name(employeeEntity.getName())
                        .type(employeeEntity.getType())
                        .gender(employeeEntity.getGender())
                        .dob(employeeEntity.getDob())
                        .mail(employeeEntity.getMail())
                        .phone(employeeEntity.getPhone())
                        .address(employeeEntity.getAddress())
                        .state(employeeEntity.getState())
                        .country(employeeEntity.getCountry())
                        .zipCode(employeeEntity.getZipCode())
                        .department(employeeEntity.getDepartmentEntity().getDepartmentName())
                        .userId(employeeEntity.getUserEntity().getId())
//                        .managerId(employeeEntity.getDepartmentEntity().getManager().getId())
                        .managerId(employeeEntity.getUserEntity().getManager())
                        .managerName(userRepository.getNameOfUser(employeeEntity.getUserEntity().getManager()))
                        .manager(employeeEntity.isManager())
                        .build();

                employeeDtoList.add(employeeDto);
            }
        }
        return employeeDtoList;
    }

    @Override
    public void updateEmployee(EmployeeDto employeeDto) {
        long employeeCode = employeeDto.getCode();

        EmployeeEntity employeeEntity = employeeRepository.findByCode(employeeCode)
                .orElseThrow(() -> new GeneralException("Employee not found"));

        DepartmentEntity departmentEntity = departmentRepository.findByDepartmentNameIgnoreCase(employeeDto.getDepartment())
                .orElseThrow(() -> new GeneralException("Department not exists"));

        UserEntity userEntity = userRepository.findById(employeeDto.getUserId())
                .orElseThrow(() -> new GeneralException("User not exists"));

        long phone = employeeDto.getPhone();
        if (phone < 999999999) {
            throw new GeneralException("Phone number must contain 10 digits");
        }

        employeeEntity.setEmpId(employeeDto.getEmpId());
        employeeEntity.setName(employeeDto.getName());
        employeeEntity.setGender(employeeDto.getGender());
        employeeEntity.setDob(employeeDto.getDob());
        employeeEntity.setMail(employeeDto.getMail());
        employeeEntity.setPhone(employeeDto.getPhone());
        employeeEntity.setAddress(employeeDto.getAddress());
        employeeEntity.setState(employeeDto.getState());
        employeeEntity.setCountry(employeeDto.getCountry());
        employeeEntity.setZipCode(employeeDto.getZipCode());
        employeeEntity.setManager(employeeDto.isManager());
        employeeEntity.setDepartmentEntity(departmentEntity);
        employeeEntity.setUserEntity(userEntity);

        employeeRepository.save(employeeEntity);
    }

    @Override
    public void uploadImage(String image, long employeeId) throws IOException {
        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new GeneralException("Employee not found"));

        employeeEntity.setImage(image);

        employeeRepository.save(employeeEntity);
    }

    @Override
    public String getImage(long employeeId) throws IOException {
        EmployeeEntity employeeEntity = employeeRepository.findByCode(employeeId)
                .orElseThrow(() -> new GeneralException("Employee not found"));

        return employeeEntity.getImage();
    }

    @Override
    public List<EmployeeNameIdDto> getEmployeeNameId( int manager) {

        if (manager == 1){
            List<Object[]> employeeNameIdList = employeeRepository.getManagerNameId();

            return employeeNameIdList.stream()
                    .map(
                            obj -> EmployeeNameIdDto.builder()
                                    .name((String) obj[0])
                                    .code((Long) obj[1])
                                    .empId((Long) obj[2])
                                    .build()
                    )
                    .collect(Collectors.toList());
        }
        List<Object[]> employeeNameIdList = employeeRepository.getEmployeeNameId();
        return employeeNameIdList.stream()
                .map(
                        obj -> EmployeeNameIdDto.builder()
                                .name((String) obj[0])
                                .code((Long) obj[1])
                                .empId((Long) obj[2])
                                .build()
                )
                .collect(Collectors.toList());
    }

    @Override
    public List<?> getEmployeeNameIdForManager() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long id =  customUserDetails.getUserId();

        List<Object[]> employeeDetailsForManger = employeeRepository.getEmployeeNameIdForManager(id);
        var employeeDetailsForMangerList = employeeDetailsForManger
                .stream()
                .map((employeeDetailObj)-> Map.of(
                        "userId",employeeDetailObj[0],
                        "empName",employeeDetailObj[1],
                        "empID",employeeDetailObj[2],
                        "code",employeeDetailObj[3]
                ))
                .toList();

        return employeeDetailsForMangerList;
    }

    @Override
    public List<?> getEmployeeNameIdForAdmin() {

        List<Object[]> employeeDetailsForManger = employeeRepository.getEmployeeNameIdForAdmin();
        var employeeDetailsForMangerList = employeeDetailsForManger
                .stream()
                .map((employeeDetailObj)-> Map.of(
                        "userId",employeeDetailObj[0],
                        "empName",employeeDetailObj[1],
                        "empID",employeeDetailObj[2],
                        "code",employeeDetailObj[3]
                ))
                .toList();

        return employeeDetailsForMangerList;
    }

}
