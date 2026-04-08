package com.management.Employee.Laptop.DTOs;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class LaptopRequestDTO {

    private String brand;
    private String model;
    private String ram;
    private String rom;
}
