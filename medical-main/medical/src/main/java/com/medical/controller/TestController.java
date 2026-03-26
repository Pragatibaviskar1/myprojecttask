package com.medical.controller;


    

 // MUST match folder "controller"

import com.medical.service.PatientService;
import com.medical.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/test")
    public String test() {
        return patientService.getPatientInfo() + " & " + doctorService.getDoctorInfo();
    }
}