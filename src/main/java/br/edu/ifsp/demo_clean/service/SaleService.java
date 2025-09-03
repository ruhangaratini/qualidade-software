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
public class SaleService {
    private final SaleRepository saleRepository;

    public SaleService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    public void addSale(int customerId, int carId) {
        final Sale sale = new Sale(new Customer(), new Car());
        sale.customer.id = customerId;
        sale.car.id = carId;

        saleRepository.save(sale);
    }

    public List<Sale> listAllSales() {
        return saleRepository.findAll();
    }
}
