package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.departmentTask.DepartmentTaskRequestDto;
import com.rkt.app.dto.responseDto.departmentTask.DepartmentTaskDropdownDto;
import com.rkt.app.dto.responseDto.departmentTask.DepartmentTaskResponseDto;
import com.rkt.app.service.DepartmentTaskService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/department/task")
@CrossOrigin("*")
public class DepartmentTaskController {

    @Autowired
    private  DepartmentTaskService departmentTaskService;

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping("/add-tasks")
    public ResponseEntity<?> createDepartmentTasks(@RequestBody @Valid DepartmentTaskRequestDto requestDto)
    {
        log.info("Creating Department dedicated task.....");
        return new ResponseEntity<>(departmentTaskService.createDepartmentTask(requestDto),HttpStatus.CREATED);
    }

    @GetMapping("/get-department-tasks")
    public ResponseEntity<List<DepartmentTaskResponseDto>> getAllDepartmentTasks()
    {
        log.info("Fetching all the tasks for the given department....");
        return ResponseEntity.ok(departmentTaskService.getTasksForLoggerInUser());
    }

    @GetMapping("/get-department-tasks-dropdown")

    public ResponseEntity<List<DepartmentTaskDropdownDto>> getAllTasksDropDown()
    {
        log.info("Fetching all the tasks in dropdown for the given department....");
        return ResponseEntity.ok(departmentTaskService.getTaskDropdownForLoggedInUser());
    }
}
