package br.edu.ifsp.demo_clean.controller;

import br.edu.ifsp.demo_clean.dto.CarCreateDto;
import br.edu.ifsp.demo_clean.service.CarService;
import org.springframework.web.bind.annotation.*;

import br.edu.ifsp.demo_clean.model.Car;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.*;

@RestController
@RequestMapping("/api/car")
@Tag(name = "Consumer ", description = "Responsável por controlar as replicações das tabelas")

public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping("/")
    public String addCar(@RequestBody CarCreateDto carCreateDto) {
        final Car car = new Car(carCreateDto.name, carCreateDto.color, carCreateDto.price, null);
        carService.addCar(car);
        return "ok carro";
    }

    @GetMapping("/")
    public List<Car> ListCars() {
        return carService.listAllCars();
    }
}