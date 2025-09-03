package br.edu.ifsp.demo_clean.service;

import org.springframework.stereotype.Service;

import br.edu.ifsp.demo_clean.model.Car;
import br.edu.ifsp.demo_clean.model.Customer;
import br.edu.ifsp.demo_clean.model.Sale;
import br.edu.ifsp.demo_clean.repository.CarRepository;
import br.edu.ifsp.demo_clean.repository.CustomerRepository;
import br.edu.ifsp.demo_clean.repository.SaleRepository;

import java.util.*;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void addCustomer(Customer c) {
        customerRepository.save(c);
    }

    public List<Customer> listAllCustomers() {
        return customerRepository.findAll();
    }
}
