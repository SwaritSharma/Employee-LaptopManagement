package com.management.Employee.Laptop.Repositories;

import com.management.Employee.Laptop.Entities.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepo extends JpaRepository<Laptop,String> {

}
