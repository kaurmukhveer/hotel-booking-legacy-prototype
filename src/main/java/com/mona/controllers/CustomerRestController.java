package com.mona.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.mona.models.Customer;
import com.mona.services.CustomerBusinessServiceInterface;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    @Autowired
    private CustomerBusinessServiceInterface customerService;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") int id) {
        Customer customer = customerService.getById(id);
        if (customer != null) {
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    
    public ResponseEntity<String> addCustomer(@RequestBody Customer customer) {
        boolean success = customerService.addCustomer(customer);
        if (success) {
            return new ResponseEntity<>("Customer added successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to add customer", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCustomer(@PathVariable("id") int id, @RequestBody Customer updatedCustomer) {
        boolean success = customerService.updateCustomer(id, updatedCustomer);
        if (success) {
            return new ResponseEntity<>("Customer updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to update customer", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable("id") int id) {
        boolean success = customerService.deleteCustomer(id);
        if (success) {
            return new ResponseEntity<>("Customer deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete customer", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
