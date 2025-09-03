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
public class CarService {
    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void addCar(Car car) {
        carRepository.save(car);
    }

    public List<Car> listAllCars() {
        return carRepository.findAll();
    }
}
