package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Customer;
import com.devanktu.pos_system.repository.CustomerRepository;
import com.devanktu.pos_system.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return this.customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) throws Exception {
        Customer customerToUpdate = this.customerRepository.findById(id).orElseThrow(
                () -> new Exception("Customer not found.")
        );
        customerToUpdate.setFullName(customer.getFullName());
        customerToUpdate.setEmail(customer.getEmail());
        customerToUpdate.setPhone(customer.getPhone());
        return this.customerRepository.save(customerToUpdate);
    }

    @Override
    public void deleteCustomer(Long id) throws Exception {
        Customer currentCustomer = this.customerRepository.findById(id).orElseThrow(
                () -> new Exception("Customer not found.")
        );
        this.customerRepository.delete(currentCustomer);
    }

    @Override
    public Customer getCustomer(Long id) throws Exception {
        return this.customerRepository.findById(id).orElseThrow(
                () -> new Exception("Customer not found.")
        );
    }

    @Override
    public List<Customer> getAllCustomers() {
        return this.customerRepository.findAll();
    }

    @Override
    public List<Customer> searchCustomers(String keyword) {
        return this.customerRepository
                .findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword);
    }
}
