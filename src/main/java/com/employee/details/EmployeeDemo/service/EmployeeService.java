package com.employee.details.EmployeeDemo.service;

import com.employee.details.EmployeeDemo.entity.Employee;
import com.employee.details.EmployeeDemo.repository.EmployeeRepository;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;


@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private CacheManager cacheManager;
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    public Employee addEmployee(Employee employee)
    {
        logger.info("Saved into the Database ");
        return employeeRepository.save(employee);
    }

    /*@PostConstruct
    public void getCache() {
        Cache cache = cacheManager.getCache("employee");
        System.out.println("=================");
        System.out.println(cache.evictIfPresent("employee"));

        System.out.println("************************");
    }*/
    @Cacheable(cacheNames = "employee",key="'allEmployees'")
    public List<Employee> getAllDetails()
    {
        logger.info("fetched all details from the database");
        return employeeRepository.findAll();
    }

    @Cacheable(cacheNames = "employee",key="#id")
    public Employee getEmployeeById(int id)
    {
        logger.info("fetched specidfic employee details from the database");
        return employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee Details Not Found for the mentioned ID"));
    }
    @CacheEvict(cacheNames = "employee",key="#id",allEntries = true)
    public void deleteEmployeeById(int id)
    {
        logger.info("Deleted successfully from teh database");
        employeeRepository.deleteById(id);
    }
    @CachePut(cacheNames = "employee",key="#employee.id")
    public Employee updateEmployee(Employee employee)
    {
        logger.info("Updated Employye into DataBase");
        Employee emp = employeeRepository.findById(employee.getId()).orElseThrow(()-> new RuntimeException("Employee Not Found with the ID: "+employee.getId()));
        emp.setAddress(employee.getAddress());
        emp.setName(employee.getName());
        emp.setMobileNo(employee.getMobileNo());
        return employeeRepository.save(emp);

    }


}
