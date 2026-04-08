package com.management.Employee.Laptop.controllers;

import com.management.Employee.Laptop.DTOs.LaptopRequestDTO;
import com.management.Employee.Laptop.Services.LaptopServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/laptop")
public class LaptopController {

    private final LaptopServices ls;

    @PostMapping("/add")
    public ResponseEntity<LaptopRequestDTO> addLaptop(@RequestBody LaptopRequestDTO l){
        return new ResponseEntity<>(ls.addLaptop(l), HttpStatus.CREATED);
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<LaptopRequestDTO>> fetchAll(){
        return new ResponseEntity<>(ls.fetchAll(),HttpStatus.OK);
    }

    @GetMapping("/fetchById/{id}")
    public ResponseEntity<LaptopRequestDTO> fetchByID(@PathVariable String id){
        LaptopRequestDTO lrd=ls.fetchByID(id);
        if(lrd!=null)
            return new ResponseEntity<>(lrd,HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
