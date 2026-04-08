package com.management.Employee.Laptop.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String laptopId;
    private String brand;
    private String model;
    private String ram;
    private String rom;
}
