package com.management.Employee.Laptop.Services;

import com.management.Employee.Laptop.DTOs.EmployeeRequestDTO;
import com.management.Employee.Laptop.DTOs.EmployeeResponseDTO;
import com.management.Employee.Laptop.Entities.Employee;
import com.management.Employee.Laptop.Entities.Laptop;
import com.management.Employee.Laptop.Repositories.EmployeeRepo;
import com.management.Employee.Laptop.Repositories.LaptopRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServices {

    private final EmployeeRepo er;
    private final LaptopRepo lr;


    public EmployeeResponseDTO assignLaptop(EmployeeRequestDTO erd) {
        Optional<Laptop> l=lr.findById(erd.getLaptopId());
        if(l.isPresent()){
            Employee emp=new Employee();
            emp.setLaptop(l.get());
            emp.setEmpName(erd.getEmpName());
            emp.setMail(erd.getMail());
            emp.setDepartment(erd.getDepartment());
            emp.setDesignation(erd.getDesignation());

            //update emp to saved emp in table to get empId as generate by system
            emp=er.save(emp);

            EmployeeResponseDTO rd=responseCreate(new EmployeeResponseDTO(),emp);
            return rd;
        }
        return null;
    }


    public List<EmployeeResponseDTO> getEmployees() {
        List<Employee> el=er.findAll();
        if(el.isEmpty()){
            return new ArrayList<>();
        }
        List<EmployeeResponseDTO> edl=new ArrayList<>();
        for (Employee e:el){
            edl.add(responseCreate(new EmployeeResponseDTO(),e));
        }
        return edl;
    }

    public EmployeeResponseDTO responseCreate(EmployeeResponseDTO rd,Employee emp){
        rd.setEmpId(emp.getEmpId());
        rd.setEmpName(emp.getEmpName());
        rd.setMail(emp.getMail());
        rd.setDepartment(emp.getDepartment());
        rd.setDesignation(emp.getDesignation());
        rd.setLaptopId(emp.getLaptop().getLaptopId());
        rd.setBrand(emp.getLaptop().getBrand());
        rd.setModel(emp.getLaptop().getModel());
        rd.setRam(emp.getLaptop().getRam());
        rd.setRom(emp.getLaptop().getRom());

        return rd;
    }

    public Optional<EmployeeResponseDTO> getEmpByID(String id) {
        Optional<Employee> emp=er.findById(id);
        if(emp.isPresent()) {
            EmployeeResponseDTO res = responseCreate(new EmployeeResponseDTO(), emp.get());
            return Optional.of(res);
        }
        return Optional.empty();


    }
}
