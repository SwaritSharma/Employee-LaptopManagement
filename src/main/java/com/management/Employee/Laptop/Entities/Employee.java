package com.management.Employee.Laptop.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String empId;

    private String empName;
    @Email
    private String mail;
    private String department;
    private String designation;

    @OneToOne
    @JoinColumn(name="Laptop id")
    private Laptop laptop;
}
