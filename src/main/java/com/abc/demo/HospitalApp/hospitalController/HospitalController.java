package com.abc.demo.HospitalApp.hospitalController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.demo.HospitalApp.hospitalEntity.HospitalEntity;
import com.abc.demo.HospitalApp.hospitalService.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    HospitalService hospitalService;

    @PostMapping("/create")
    public String recieveData(@RequestBody HospitalEntity hospitalDetails) {

        System.out.println(hospitalDetails.getHospitalId());
        System.out.println(hospitalDetails.getHospitalName());
        System.out.println(hospitalDetails.getHospitalSpeciality());

        return hospitalService.createHospital(hospitalDetails);
    }

    @GetMapping("/readall")
    public List<HospitalEntity> readAllHospitals() {
        return hospitalService.readAllHospitals();
    }
    @GetMapping("/{id}")
    public HospitalEntity readParticularHospital(@PathVariable Integer id) {
        return hospitalService.readParticularHospital(id);
    }

    @DeleteMapping("/delete/{hospitalId}")
    public String deleteParticularHospital(@PathVariable Integer hospitalId) {
        return hospitalService.deleteParticularHospital(hospitalId);
    }
}