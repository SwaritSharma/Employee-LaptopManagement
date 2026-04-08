package com.management.Employee.Laptop.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeResponseDTO {

    private String empId;
    private String empName;
    private String mail;
    private String department;
    private String designation;
    private String laptopId;
    private String brand;
    private String model;
    private String ram;
    private String rom;
}
