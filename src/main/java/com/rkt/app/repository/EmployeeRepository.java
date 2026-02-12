package com.rkt.app.repository;

import com.rkt.app.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity , Long> {

    Optional<EmployeeEntity> findByCode(long employeeCode);

    @Query(value = "Select * from employee where is_manager = true" , nativeQuery = true)
    List<EmployeeEntity> findAllByIsManager();

    EmployeeEntity findByUserEntity_Id(Long id);

    boolean existsByEmpId(long empId);

    @Query(value = "Select e.name,e.code,e.emp_id from employee e" , nativeQuery = true)
    List<Object[]> getEmployeeNameId();

    @Query(value = "Select e.user_id from employee e where e.emp_id = ?1" , nativeQuery = true)
    long findUserIdByEmp_id(long emp_id);

    Optional<EmployeeEntity> findByEmpId(long empId);

    @Query(value = "SELECT name, code, emp_id FROM employee where is_manager = true" , nativeQuery = true)
    List<Object[]> getManagerNameId();

    @Query(value = """
            select u.id, u.name, e.emp_id, e.code from users u
            join employee e
            on e.user_id = u.id
            where u.manager = ?1
            """ , nativeQuery = true)
    List<Object[]> getEmployeeNameIdForManager(long id);

    @Query(value = """
            select u.id, u.name, e.emp_id, e.code from users u
            join employee e
            on e.user_id = u.id
            """ , nativeQuery = true)
    List<Object[]> getEmployeeNameIdForAdmin();

    @Query(value = """
           select d.code from employee e 
           join department d on d.code = e.department_entity_code
           where e.user_id = :userId
           """,nativeQuery = true)
    Long findDepartmentCodeByUserIdNative(Long userId);
}
