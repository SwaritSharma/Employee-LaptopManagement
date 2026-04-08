package com.management.Employee.Laptop.Services;

import com.management.Employee.Laptop.DTOs.LaptopRequestDTO;
import com.management.Employee.Laptop.Entities.Laptop;
import com.management.Employee.Laptop.Repositories.LaptopRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LaptopServices {

    private final LaptopRepo lr;
    public LaptopRequestDTO addLaptop(LaptopRequestDTO l) {
        Laptop laptop=new Laptop();
        laptop.setBrand(l.getBrand());
        laptop.setModel(l.getModel());
        laptop.setRam(l.getRam());
        laptop.setRom(l.getRom());

        lr.save(laptop);

        LaptopRequestDTO lrd=new LaptopRequestDTO();
        lrd.setBrand(l.getBrand());
        lrd.setModel(l.getModel());
        lrd.setRam(l.getRam());
        lrd.setRom(l.getRom());

        return lrd;
    }

    public List<LaptopRequestDTO> fetchAll() {
        List<Laptop> ll=lr.findAll();
        List<LaptopRequestDTO> lrdl=new ArrayList<>();

        for(Laptop temp:ll){
            LaptopRequestDTO lrd=new LaptopRequestDTO();
            lrd.setModel(temp.getModel());
            lrd.setBrand(temp.getBrand());
            lrd.setRam(temp.getRam());
            lrd.setRom(temp.getRom());
            lrdl.add(lrd);
        }
        return lrdl;
    }


    public LaptopRequestDTO fetchByID(String id) {
         Optional<Laptop> res=lr.findById(id);

         if(res.isPresent()){
             Laptop l=res.get();
             LaptopRequestDTO lrd=new LaptopRequestDTO();
             lrd.setModel(l.getModel());
             lrd.setBrand(l.getBrand());
             lrd.setRam(l.getRam());
             lrd.setRom(l.getRom());
             return lrd;
         }
         return null;
    }


}
