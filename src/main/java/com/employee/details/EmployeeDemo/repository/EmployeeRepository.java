package com.employee.details.EmployeeDemo.repository;

import com.employee.details.EmployeeDemo.entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {


}
