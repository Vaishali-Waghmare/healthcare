package com.demo.healthcare;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JPARepositoryDemo implements CommandLineRunner {

    private final PatientRepository patientRepository;

    public JPARepositoryDemo(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Patient p1 = new Patient("john doe", 32);
        patientRepository.save(p1);

        Patient p2 = new Patient("john doe", 32);
        patientRepository.save(p2);

        List<Patient> patientList = (List<Patient>) patientRepository.findAll();
        for (Patient patient : patientList){
            System.out.println("Patient" +patient.getId());
        }

        Patient patient= patientRepository.findById(Long.valueOf(1)).get();
        System.out.println(patient.getName());
    }
}

