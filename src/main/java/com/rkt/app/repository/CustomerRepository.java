package com.rkt.app.repository;

import com.rkt.app.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface CustomerRepository extends JpaRepository<CustomerEntity,Long> {
    boolean existsByContactEmailAndContactPhone(String contactEmail, String contactPhone);

    @Query(value = """
            SELECT
            customer_name, customer_code, contact_person, contact_email, contact_phone 
            FROM customers;
            """ , nativeQuery = true)
    List<Object[]> getAllCustomerInfo();
}
