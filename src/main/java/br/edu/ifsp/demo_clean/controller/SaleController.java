package br.edu.ifsp.demo_clean.controller;

import br.edu.ifsp.demo_clean.dto.SaleCreateDto;
import br.edu.ifsp.demo_clean.model.Car;
import br.edu.ifsp.demo_clean.model.Customer;
import br.edu.ifsp.demo_clean.service.SaleService;
import org.springframework.web.bind.annotation.*;

import br.edu.ifsp.demo_clean.model.Sale;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.*;

@RestController
@RequestMapping("/api/sale")
@Tag(name = "Consumer ", description = "Responsável por controlar as replicações das tabelas")

public class SaleController {
    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping("/")
    public String addSale(@RequestBody SaleCreateDto saleCreateDto) {
        saleService.addSale(saleCreateDto.customerId, saleCreateDto.carId);
        return "ok venda";
    }

    @GetMapping("/")
    public List<Sale> listSales() {
        return saleService.listAllSales();
    }
}