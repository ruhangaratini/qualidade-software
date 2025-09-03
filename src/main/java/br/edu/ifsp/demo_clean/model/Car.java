package br.edu.ifsp.demo_clean.model;

import jakarta.persistence.*;

@Entity
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    public String name;
    public String color;
    public double price;

    @ManyToOne
    public Customer customer;

    public Car() {
    }

    public Car(String name, String color, double price, Customer customer) {
        this.name = name;
        this.color = color;
        this.price = price;
        this.customer = customer;
    }
}

