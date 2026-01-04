package org.example.Entities;

import org.example.Libs.Copyable;
import org.example.Libs.IDGen.DoctorIDGenerator;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Doctor extends Person implements Copyable<Doctor> {
    private double fee;
    private String doctorId = DoctorIDGenerator.generate();
    private Specialization specialization;

    public Doctor(
        String name, 
        int age, 
        double fee,
        String gender, 
        String phoneNo,
        Specialization specialization
    ) {

        super(name, age, gender, phoneNo);
        this.fee = fee;
        this.specialization = specialization;
    }

    public Doctor(Doctor other) {
        super(
            other.name, 
            other.age, 
            other.gender, 
            other.phoneNo
        );
    
        this.fee = other.fee;
        this.doctorId = other.doctorId;
        this.specialization = other.specialization;
    }

    @Override
    public Doctor copy() {
        return new Doctor(this);
    }
}
