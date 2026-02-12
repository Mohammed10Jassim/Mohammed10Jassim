package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.employee.EmployeeDto;
import com.rkt.app.service.EmployeeService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DataFormatException;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add-employee")
    public ResponseEntity<?> addNewEmployee(@Valid  @RequestBody() EmployeeDto employeeDto){
        System.out.println(employeeDto);
        employeeService.addNewEmployee(employeeDto);
        return ResponseEntity.ok("Employee Added");
    }

    @PutMapping("/update-employee")
    public ResponseEntity<?> updateEmployee(@Valid @RequestBody() EmployeeDto employeeDto){
        employeeService.updateEmployee(employeeDto);
        return ResponseEntity.ok("Employee updated");

    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllEmployee( @RequestParam(required = false , name = "manager",defaultValue = "0") int manager){
        return ResponseEntity.ok(employeeService.getAllEmployee(manager));
    }

    @PostMapping("/upload-image")
    public ResponseEntity<?> uploadImage(@RequestParam("image") String image , @RequestParam("employeeId") long employeeId) throws IOException {
        employeeService.uploadImage(image,employeeId);
        return ResponseEntity.ok("Image uploaded ");
    }

    @GetMapping("/get-image")
    public ResponseEntity<?> getImage(@RequestParam("employeeId") long employeeId) throws IOException, DataFormatException {
        return ResponseEntity.status(HttpStatus.OK)
                .body(employeeService.getImage(employeeId));
    }

    @GetMapping("/get-employee-name-id")
    public ResponseEntity<?> getEmployeeNameId(@RequestParam(required = false , name = "manager",defaultValue = "0") int manager){
        return ResponseEntity.ok(employeeService.getEmployeeNameId(manager));
    }

    @GetMapping("/get-employee-name-id-for-manager")
    public ResponseEntity<?> getEmployeeNameIdForManager(){
        return ResponseEntity.ok(employeeService.getEmployeeNameIdForManager());
    }

    @GetMapping("/get-employee-name-id-for-admin")
    public ResponseEntity<?> getEmployeeNameIdForAdmin(){
        return ResponseEntity.ok(employeeService.getEmployeeNameIdForAdmin());
    }
}
