package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.role.RoleDto;
import com.rkt.app.dto.responseDto.role.RoleResponseDto;
import com.rkt.app.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping("/add-role")
    public ResponseEntity<?> addNewRole(@Valid @RequestBody() RoleDto roleDto){
        roleService.addNewRole(roleDto);

        return ResponseEntity.ok("Role added...");
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllRoles(){
        return ResponseEntity.ok(roleService.getAllRoles());
    }


    @GetMapping("/get-all-user-by-role")
    public ResponseEntity<?> getAllUserListByRole(@RequestParam(value="role",defaultValue = "MANAGER") String role){
        return ResponseEntity.ok(roleService.getAllUserListByRole(role));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteRole(@RequestParam("roleId") long roleId){
        roleService.deleteRole(roleId);
        return ResponseEntity.ok("Role deleted successfully");
    }

    @DeleteMapping("/delete-all")
    public ResponseEntity<?> deleteAllRoleById(@RequestBody()List<Integer> listOfId){
        System.out.println(listOfId);
        roleService.deleteAllRoleById(listOfId);
        return ResponseEntity.ok("Selected roles deleted successfully");
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateRole(@RequestBody()RoleResponseDto roleResponseDto){
        roleService.updateRole(roleResponseDto);
        return ResponseEntity.ok("Role Updated");
    }
}
