package com.management.Employee.Laptop.Repositories;

import com.management.Employee.Laptop.Entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,String> {

}
