package org.example.Services.Patient;

import java.util.List;
import org.example.Entities.Patient;
import org.example.Libs.Result.Result;
import org.example.Repositories.Patient.IPatientRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class PatientService implements IPatientService {

    IPatientRepository patientRepository;

    @Override
    public Patient addPatient(Patient patient) {
        return this.patientRepository.save(patient);
    }

    @Override
    public Result<Patient, String> removePatient(String patientId) {
        var optPatient = this.patientRepository.delete(patientId);

        return optPatient.isPresent()
                    ? Result.ok(optPatient.get())
                    : Result.err("Failed to delete Patient having id: " + patientId);
    }

    @Override
    public Result<Patient, String> updatePatient(String patientId, Patient patient) {
        var optPatient = this.patientRepository.update(patientId, patient);

        return optPatient.isPresent()
                    ? Result.ok(optPatient.get())
                    : Result.err("Failed to update Patient having id: " + patientId);

    }

    @Override
    public Result<Patient, String> getPatientById(String patientId) {
        var optPatient = this.patientRepository.findById(patientId);

        return optPatient.isPresent()
                    ? Result.ok(optPatient.get())
                    : Result.err("Patient having id '" + patientId + "' not found.");
    }

    @Override
    public List<Patient> searchBy(String key) {
        
        var patients = patientRepository.findAll()
                .stream()
                .filter(item ->
                        item.getName().contains(key) ||
                        item.getGender().contains(key) ||
                        item.getPatientId().contains(key) ||
                        item.getPhoneNo().contains(key)
                ).toList();
        
        return patients;
    }
}
