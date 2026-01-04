package org.example.Entities;

import java.time.LocalTime;

import org.example.Libs.Copyable;
import org.example.Libs.IDGen.MedicalRecordIDGenerator;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MedicalRecord implements Copyable<MedicalRecord> {
    private String recordId = MedicalRecordIDGenerator.generate();
    private String notes;
    private String doctorId;
    private String patientId;
    private LocalTime appointmentTime;

    public MedicalRecord(String notes, String doctorId, String patientId, LocalTime appointmentTime) {
        this.notes = notes;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.appointmentTime = appointmentTime;
    }

    public MedicalRecord(MedicalRecord other) {
        this.doctorId = other.doctorId;
        this.patientId = other.patientId;
        this.notes = other.notes;
        this.appointmentTime = other.appointmentTime;
    }

    @Override
    public MedicalRecord copy() {
        return new MedicalRecord(this);
    }
}
