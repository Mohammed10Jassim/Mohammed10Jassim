package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.customer.CustomerDto;
import com.rkt.app.dto.requestDto.customer.CustomerUpdateDto;
import com.rkt.app.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/add-customer")
    public ResponseEntity<?> createCustomer(@Valid @RequestBody()CustomerDto customerDto) {

        customerService.addNewCustomer(customerDto);

        return ResponseEntity.ok("customer added successfully.");
    }

    @GetMapping("/get-all-name-id")
    public ResponseEntity<?> getAllCustomerNameIdDto() {
        return ResponseEntity.ok(customerService.getAllCustomerNameIdDto());
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }


    @GetMapping("/get")
    public ResponseEntity<?> getCustomersWithPagination(@RequestParam(value = "pageNumber",defaultValue = "0") int pageNumber,
                                                        @RequestParam(value = "pageSize", defaultValue = "10") int pageSize
                                                        ) {
        return ResponseEntity.ok(customerService.getCustomersWithPagination(pageNumber,pageSize));
    }

    @PutMapping("/update-customer")
    public ResponseEntity<?> updateCustomer(@RequestBody() CustomerUpdateDto customerUpdateDto){
        return ResponseEntity.ok(customerService.updateCustomer(customerUpdateDto));
    }

    @DeleteMapping("/delete-customer")
    public ResponseEntity<?> deleteCustomer(@RequestParam("id") long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok("Customer deleted successfully");
    }

    @GetMapping("/download-customer-excel")
    public ResponseEntity<?> downloadCustomerExcel() {
        ByteArrayInputStream data = customerService.downloadCustomerInfo();

        InputStreamResource file = new InputStreamResource(data);
        String fileName = "customers.xlsx";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=" + fileName)
                .contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(file);
    }
}
