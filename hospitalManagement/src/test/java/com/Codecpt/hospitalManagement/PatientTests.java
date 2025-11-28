package com.Codecpt.hospitalManagement;

import com.Codecpt.hospitalManagement.Service.PatientService;
import com.Codecpt.hospitalManagement.entity.Patient;
import com.Codecpt.hospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTests {


    @Autowired
    private PatientService patientService;

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods() {
        Patient patient = patientService.getPatientById(1L);

    //    Patient patient = patientService.getPatientById(1L);
        System.out.println(patient);
    }
}


