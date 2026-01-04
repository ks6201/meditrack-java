package org.example.Services.MedicalHistory;

import org.example.Entities.MedicalRecord;
import org.example.Libs.Result.Result;
import org.example.Repositories.MedicalHistory.IMedicalHistoryRepository;

public class MedicalHistoryService implements IMedicalHistoryService {

    private IMedicalHistoryRepository medicalHistoryRepository;

    public MedicalHistoryService(
        IMedicalHistoryRepository repo
    ) {
        this.medicalHistoryRepository = repo;
    }

    @Override
    public MedicalRecord addMedicalRecord(MedicalRecord record) {
        return this.medicalHistoryRepository.save(record);
    }

    @Override
    public Result<MedicalRecord, String> getMedicalRecordById(String medicalRecordId) {
        var optRecord = this.medicalHistoryRepository.findById(medicalRecordId);

        return optRecord.isPresent()
                    ? Result.ok(optRecord.get())
                    : Result.err("MedicalRecord having id '" + medicalRecordId + "' not found.");
    }

    @Override
    public Result<MedicalRecord, String> getMedicalRecordByPatientId(String patientId) {
        var records = this.medicalHistoryRepository.findAll();

        MedicalRecord recordFound = null;
        for(var record : records) {
            if(!record.getPatientId().equals(patientId)) continue;
            recordFound = record;
        }

        return recordFound != null
                    ? Result.ok(recordFound)
                    : Result.err("MedicalRecord having Patient id '" + patientId + "' not found."); 
    }

    @Override
    public Result<MedicalRecord, String> getMedicalRecordByDoctorId(String doctorId) {
        var records = this.medicalHistoryRepository.findAll();

        MedicalRecord recordFound = null;
        for(var record : records) {
            if(!record.getDoctorId().equals(doctorId)) continue;
            recordFound = record;
        }

        return recordFound != null
                    ? Result.ok(recordFound)
                    : Result.err("MedicalRecord having Doctor id '" + doctorId + "' not found."); 
    }

}
