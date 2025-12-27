package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {

    private final CustomerRepo customerRepo;

    public CustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    public Customer addCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepo.findById(id);
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        return customerRepo.findById(id).map(customer -> {
            customer.setCustomerName(updatedCustomer.getCustomerName());
            customer.setEmail(updatedCustomer.getEmail());
            customer.setPhoneNumber(updatedCustomer.getPhoneNumber());
            customer.setAddress(updatedCustomer.getAddress());
            customer.setCreditScore(updatedCustomer.getCreditScore());
            return customerRepo.save(customer);
        }).orElse(null);
    }

    public Page<Customer> getCustomersWithPagination(int pageNumber, int pageSize) {
        return customerRepo.findAll(PageRequest.of(pageNumber, pageSize));
    }

    public Optional<Customer> getCustomerByEmail(String email) {
        return customerRepo.findByEmail(email);
    }

    public List<Customer> getCustomersByCreditScore(Double creditScore) {
        return customerRepo.findByCreditScoreGreaterThanEqual(creditScore);
    }
}
