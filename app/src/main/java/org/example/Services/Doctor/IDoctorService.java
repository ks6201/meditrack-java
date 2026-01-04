package org.example.Services.Doctor;

import org.example.Entities.Appointment;
import org.example.Entities.Doctor;
import org.example.Entities.MedicalRecord;
import org.example.Libs.Searchable;
import org.example.Libs.Result.Result;

public interface IDoctorService extends Searchable<String, Doctor> {
    Doctor addDoctor(Doctor doctor);
    Result<Doctor, String> removeDoctor(String doctorId);
    Result<Doctor, String> updateDoctor(String doctorId, Doctor doctor);
    Result<Doctor, String> getDoctorById(String doctorId);
    MedicalRecord createMedicalRecord(Appointment appointment, String notes);
}
