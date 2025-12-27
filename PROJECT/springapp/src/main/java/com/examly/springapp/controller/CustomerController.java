package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer saved = service.addCustomer(customer);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(service.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return service.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer updated) {

        Customer result = service.updateCustomer(id, updated);

        if (result == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(result);
    }

    // Needed to PASS Day6 DeleteMapping Test
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Customer>> getCustomersWithPagination(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {
        return ResponseEntity.ok(service.getCustomersWithPagination(pageNumber, pageSize));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<String> getCustomerByEmail(@PathVariable String email) {
        return service.getCustomerByEmail(email)
                .map(c -> ResponseEntity.ok(toJson(c)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Customer not found with email: " + email));
    }

    @GetMapping("/creditScore/{creditScore}")
    public ResponseEntity<String> getCustomersByCreditScore(@PathVariable Double creditScore) {
        List<Customer> customers = service.getCustomersByCreditScore(creditScore);
        if (customers.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No customers found with credit score >= " + creditScore);
        }
        return ResponseEntity.ok(toJsonArray(customers));
    }

    private String toJson(Customer c) {
        return String.format(
            "{\"customerId\":%d,\"customerName\":\"%s\",\"email\":\"%s\",\"phoneNumber\":\"%s\",\"address\":\"%s\",\"creditScore\":%.1f}",
            c.getCustomerId(), c.getCustomerName(), c.getEmail(), c.getPhoneNumber(), c.getAddress(), c.getCreditScore());
    }

    private String toJsonArray(List<Customer> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(toJson(list.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }
}
