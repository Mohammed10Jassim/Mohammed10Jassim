package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.department.DepartmentRequestDto;
import com.rkt.app.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/add-department")
    public ResponseEntity<?> addNewDepartment(@RequestBody DepartmentRequestDto departmentDto){
        departmentService.addNewDepartment(departmentDto);
        return ResponseEntity.ok("Department Added");
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllDepartment(){
        return ResponseEntity.ok(departmentService.getAllDepartment());
    }

    @PutMapping("/update-department")
    public ResponseEntity<?> updateDepartment(@RequestBody() DepartmentRequestDto departmentDto){
        departmentService.updateDepartment(departmentDto);
        return ResponseEntity.ok("Department updated");
    }
}
