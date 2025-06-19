package com.employee.details.EmployeeDemo.controller;

import com.employee.details.EmployeeDemo.entity.Employee;
import com.employee.details.EmployeeDemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/post")
    public Employee addEmployee(@RequestBody Employee employee)
    {
        return employeeService.addEmployee(employee);
    }
    @GetMapping("/all")
    public List<Employee> getAllDetails()
    {
        return employeeService.getAllDetails();
    }
    @GetMapping("/fetch/{id}")
    public Employee getEmployeeById(@PathVariable int id)
    {
        return employeeService.getEmployeeById(id);
    }
    @PutMapping("/update")
    public Employee updateEmployee(@RequestBody Employee employee)
    {
        return employeeService.updateEmployee(employee);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteEmployeeById(@PathVariable int id)
    {
        employeeService.deleteEmployeeById(id);
    }
}
