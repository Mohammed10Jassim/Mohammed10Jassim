package com.rkt.app.serviceImpl;


import com.rkt.app.dto.requestDto.department.DepartmentRequestDto;
import com.rkt.app.entity.DepartmentEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.repository.DepartmentRepository;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void addNewDepartment(DepartmentRequestDto departmentDto) {
        String department = departmentDto.getDepartment();
        long managerId=departmentDto.getManagerId();

        UserEntity userEntity = userRepository.findById(managerId)
                .orElseThrow(()-> new UserNotPresentException("Record not exists"));

        if (departmentRepository.existsByDepartmentName(department) || departmentRepository.existsByManager_Id(managerId)){
            throw new GeneralException("Record already exists");
        }

        DepartmentEntity departmentEntity = DepartmentEntity
                .builder()
                .departmentName(department)
                .manager(userEntity)
                .build();

        departmentRepository.save(departmentEntity);
    }


    @Override
    public void updateDepartment(DepartmentRequestDto departmentDto) {
        long code = departmentDto.getCode();

        DepartmentEntity departmentEntity = departmentRepository.findByCode(code)
                .orElseThrow(()-> new GeneralException("Department not exists"));

        long managerId=departmentDto.getManagerId();

        UserEntity managerEntity = userRepository.findById(managerId)
                .orElseThrow(()-> new UserNotPresentException("Record not exists"));


        departmentEntity.setDepartmentName(departmentDto.getDepartment());
        departmentEntity.setManager(managerEntity);

        departmentRepository.save(departmentEntity);

    }

    @Override
    public List<?> getAllDepartment() {
        List<DepartmentRequestDto> departmentDtoList = new ArrayList<>();

        List<DepartmentEntity> listOfAllDepartment = departmentRepository.findAll();
        for (DepartmentEntity departmentEntity : listOfAllDepartment){
            DepartmentRequestDto departmentDto = DepartmentRequestDto
                    .builder()
                    .code(departmentEntity.getCode())
                    .department(departmentEntity.getDepartmentName())
//                    .managerId(departmentEntity.getManager().getId())
                    .managerName(departmentEntity.getManager()==null?"No Manager":departmentEntity.getManager().getName())
                    .build();

            departmentDtoList.add(departmentDto);
        }
        return departmentDtoList;
    }

}
