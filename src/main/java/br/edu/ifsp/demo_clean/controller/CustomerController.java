package br.edu.ifsp.demo_clean.controller;

import br.edu.ifsp.demo_clean.dto.CustomerCreateDto;
import br.edu.ifsp.demo_clean.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import br.edu.ifsp.demo_clean.model.Customer;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.*;

@RestController
@RequestMapping("/api/customer")
@Tag(name = "Consumer ", description = "Responsável por controlar as replicações das tabelas")

public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/")
    public String addCustomer(@RequestBody CustomerCreateDto customerCreateDto) {
        final Customer customer = new Customer(customerCreateDto.name);
        customerService.addCustomer(customer);
        return "ok cliente";
    }

    @GetMapping("/")
    public List<Customer> listCustomers() {
        return customerService.listAllCustomers();
    }
}