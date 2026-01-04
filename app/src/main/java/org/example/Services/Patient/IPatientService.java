package org.example.Services.Patient;

import org.example.Entities.Patient;
import org.example.Libs.Searchable;
import org.example.Libs.Result.Result;

public interface IPatientService extends Searchable<String, Patient> {
    Patient addPatient(Patient patient);
    Result<Patient, String> removePatient(String patientId);
    Result<Patient, String> updatePatient(String patientId, Patient patient);
    Result<Patient, String> getPatientById(String patientId);
}
