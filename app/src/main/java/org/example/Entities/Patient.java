package org.example.Entities;

// import java.util.ArrayList;
// import java.util.List;
// import java.util.stream.Collectors;

import org.example.Libs.Copyable;
import org.example.Libs.IDGen.PatientIDGenerator;

import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = true)
public class Patient extends Person implements Copyable<Patient> {
    private String patientId = PatientIDGenerator.generate();

    public Patient(
        String name, 
        int age, 
        String gender, 
        String phoneNo
    ) {

        super(name, age, gender, phoneNo);
    }
    
    public Patient(Patient other) {
        
        super(
            other.name, 
            other.age, 
            other.gender, 
            other.phoneNo
        );

        this.patientId = other.patientId;

        // this.medicalHistory = other.medicalHistory.stream()
        //         .map(MedicalRecord::copy)
        //         .collect(Collectors.toList());
    }
    
    @Override
    public Patient copy() {
        return new Patient(this);
    }
}
