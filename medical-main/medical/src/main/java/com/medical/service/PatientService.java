package com.medical.service;

import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final DoctorService doctorService;

    public PatientService(DoctorService doctorService) {
        this.doctorService = doctorService;
        System.out.println("PatientService Constructor Called");
    }

    public void getTreatment(String name) {
        System.out.println("Patient requesting treatment...");
        doctorService.treatPatient(name);
    }

    public String getPatientInfo() {
        return "Patient info"; // you can customize this
    }

    public String getDcotorInfo() {
        return "Doctor info"; // you can customize this
    }
}
