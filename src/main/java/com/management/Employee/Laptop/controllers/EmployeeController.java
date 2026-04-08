package com.management.Employee.Laptop.controllers;

import com.management.Employee.Laptop.DTOs.EmployeeRequestDTO;
import com.management.Employee.Laptop.DTOs.EmployeeResponseDTO;
import com.management.Employee.Laptop.Services.EmployeeServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeServices es;

    @PostMapping("/assignLaptop")
    public ResponseEntity<EmployeeResponseDTO> assignLaptop(@RequestBody EmployeeRequestDTO erd){
        EmployeeResponseDTO rd=es.assignLaptop(erd);
        if(rd!=null)
            return new ResponseEntity<>(rd,HttpStatus.CREATED);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/fetch")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployees(){
        return new ResponseEntity<>(es.getEmployees(),HttpStatus.OK);
    }

    @GetMapping("/fetchById/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmpByID(@PathVariable String id){
        Optional<EmployeeResponseDTO> res=es.getEmpByID(id);
        if(res.isPresent()){
            return new ResponseEntity<>(res.get(),HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
