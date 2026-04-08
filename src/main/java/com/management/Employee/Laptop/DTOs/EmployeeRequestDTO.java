package com.management.Employee.Laptop.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeRequestDTO {

    String empName;
    String mail;
    String department;
    String designation;
    String laptopId;
}
