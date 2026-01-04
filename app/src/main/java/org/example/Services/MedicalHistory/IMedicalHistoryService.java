package org.example.Services.MedicalHistory;

import org.example.Entities.MedicalRecord;
import org.example.Libs.Result.Result;

public interface IMedicalHistoryService {
    MedicalRecord addMedicalRecord(MedicalRecord record);
    Result<MedicalRecord, String> getMedicalRecordById(String medicalRecordId);
    Result<MedicalRecord, String> getMedicalRecordByPatientId(String patientId);
    Result<MedicalRecord, String> getMedicalRecordByDoctorId(String doctorId);
}
