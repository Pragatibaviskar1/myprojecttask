package com.medical.service;

import org.springframework.stereotype.Service;

@Service
public class DoctorService {

    public DoctorService() {
        System.out.println("DoctorService Constructor Called");
    }

    public void treatPatient(String name) {
        System.out.println("Doctor treating patient: " + name);
    }
}
    

