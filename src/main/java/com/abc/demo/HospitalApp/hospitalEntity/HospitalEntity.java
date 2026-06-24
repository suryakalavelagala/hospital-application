package com.abc.demo.HospitalApp.hospitalEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "hospitals")
public class HospitalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer hospitalId;

    @NotBlank
    @Size(
        min = 3,
        max = 50,
        message = "Please enter minimum 3 characters and maximum 50 characters"
    )
    private String hospitalName;

    @NotBlank
    private String hospitalSpeciality;

    // Default Constructor
    public HospitalEntity() {
        super();
    }

    // Parameterized Constructor
    public HospitalEntity(Integer hospitalId, String hospitalName, String hospitalSpeciality) {
        super();
        this.hospitalId = hospitalId;
        this.hospitalName = hospitalName;
        this.hospitalSpeciality = hospitalSpeciality;
    }

    // Getters and Setters
    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalSpeciality() {
        return hospitalSpeciality;
    }

    public void setHospitalSpeciality(String hospitalSpeciality) {
        this.hospitalSpeciality = hospitalSpeciality;
    }
}