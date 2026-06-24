package com.abc.demo.HospitalApp.hospitalService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.HospitalApp.hospitalEntity.HospitalEntity;
import com.abc.demo.HospitalApp.hospitalRepository.HospitalRepository;

@Service
public class HospitalService {

    @Autowired
    HospitalRepository HospitalRepo;

    public String createHospital(HospitalEntity HospitalDetails)
    {
        HospitalDetails.setHospitalId(null);

        System.out.println("Before Save ID = " + HospitalDetails.getHospitalId());

        HospitalRepo.save(HospitalDetails);

        return "Hospital Created Successfully";
    }

    public List<HospitalEntity> readAllHospitals()
    {
        return HospitalRepo.findAll();
    }

    public HospitalEntity readParticularHospital(Integer id) {
        return HospitalRepo.findById(id).get();
    }
    public String deleteParticularHospital(Integer hospitalId)
    {
        HospitalRepo.deleteById(hospitalId);
        return "hospital Deleted Successfully";
    }
}