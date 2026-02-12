package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.departmentTask.DepartmentTaskRequestDto;
import com.rkt.app.dto.responseDto.departmentTask.DepartmentTaskDropdownDto;
import com.rkt.app.dto.responseDto.departmentTask.DepartmentTaskResponseDto;
import com.rkt.app.entity.DepartmentEntity;
import com.rkt.app.entity.DepartmentTaskEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.DepartmentRepository;
import com.rkt.app.repository.DepartmentTaskRepository;
import com.rkt.app.repository.EmployeeRepository;
import com.rkt.app.service.DepartmentTaskService;
import com.rkt.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentTaskServiceImpl implements DepartmentTaskService {

    @Autowired
    DepartmentTaskRepository departmentTaskRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private UserService userService;

    @Override
    public List<DepartmentTaskResponseDto> createDepartmentTask(DepartmentTaskRequestDto requestDto) {

        DepartmentEntity department = departmentRepository.findByCode(requestDto.getDepartmentCode())
                .orElseThrow(()-> new GeneralException("Department not found"));

//        DepartmentTaskEntity taskEntity = DepartmentTaskEntity.builder()
//                .taskName(requestDto.getTaskName())
//                .taskDescription(requestDto.getTaskDescription())
//                .departmentEntity(department)
//                .status(true)
//                .build();
//        DepartmentTaskEntity saved = departmentTaskRepository.save(taskEntity);

        List<DepartmentTaskEntity> taskEntities = requestDto.getTasks()
                .stream()
                .map(taskDto -> DepartmentTaskEntity.builder()
                        .taskName(taskDto.getTaskName())
                        .taskDescription(taskDto.getTaskDescription())
                        .departmentEntity(department)
                        .status(true)
                        .build())
                .toList();

      List<DepartmentTaskEntity>  saved = departmentTaskRepository.saveAll(taskEntities);

      return saved.stream()
              .map(task -> DepartmentTaskResponseDto.builder()
                      .taskId(task.getId())
                      .taskName(task.getTaskName())
                      .taskDescription(task.getTaskDescription())
                      .departmentCode(department.getCode())
                      .departmentName(department.getDepartmentName())
                      .status(task.isStatus())
                      .build()
              )
              .toList();

    }

    @Override
    public List<DepartmentTaskResponseDto> getTasksForLoggerInUser() {

        UserEntity user = userService.getUserByToken();

        Long departmentCode = employeeRepository.findDepartmentCodeByUserIdNative(user.getId());

        if(departmentCode == null)
        {
            throw new GeneralException("Department not found for the logged-in user");
        }

        return departmentTaskRepository.findByDepartmentEntity_CodeAndStatus(departmentCode,true)
                .stream()
                .map(task -> DepartmentTaskResponseDto.builder()
                        .taskId(task.getId())
                        .taskName(task.getTaskName())
                        .taskDescription(task.getTaskDescription())
                        .departmentCode(departmentCode)
                        .departmentName(task.getDepartmentEntity().getDepartmentName())
                        .status(task.isStatus())
                        .build())
                .toList();
    }

    @Override
    public List<DepartmentTaskDropdownDto> getTaskDropdownForLoggedInUser() {

        UserEntity user = userService.getUserByToken();

        Long departmentCode = employeeRepository.findDepartmentCodeByUserIdNative(user.getId());

        if(departmentCode == null)
        {
            throw  new GeneralException("Department not found for the logged-in user");
        }

        return departmentTaskRepository.findByDepartmentEntity_CodeAndStatus(departmentCode,true)
                .stream()
                .map(task-> DepartmentTaskDropdownDto.builder()
                        .taskId(task.getId())
                        .taskName(task.getTaskName())
                        .build()
                ).toList();
    }
}
