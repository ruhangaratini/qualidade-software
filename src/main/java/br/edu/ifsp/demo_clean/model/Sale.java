package br.edu.ifsp.demo_clean.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int saleId;

    @ManyToOne
    public Customer customer;

    @ManyToOne
    public Car car;

    public LocalDate date;

    public Sale() {
    }

    public Sale(Customer customer, Car car) {
        this.customer = customer;
        this.car = car;
        this.date = LocalDate.now();
    }
}