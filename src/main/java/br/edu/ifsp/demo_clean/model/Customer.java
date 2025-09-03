package br.edu.ifsp.demo_clean.model;

import jakarta.persistence.*;

import java.util.*;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    public String name;

    @OneToMany(mappedBy = "customer")
    public List<Car> cars = new ArrayList<>();

    public Customer() {
    }

    public Customer(String name) {
        this.name = name;
    }
}
