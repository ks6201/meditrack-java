package org.example.Services.Doctor;

import java.util.List;
import java.util.ArrayList;

import org.example.Entities.Appointment;
import org.example.Entities.AppointmentStatus;
import org.example.Entities.Doctor;
import org.example.Entities.MedicalRecord;
import org.example.Libs.Result.Result;
import org.example.Repositories.Doctor.IDoctorRepository;
import org.example.Services.Appointment.IAppointmentService;
import org.example.Services.MedicalHistory.IMedicalHistoryService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class DoctorService implements IDoctorService {

    private IDoctorRepository doctorRepository;
    private IAppointmentService appointmentService;
    private IMedicalHistoryService medicalHistoryService;

    @Override
    public Doctor addDoctor(Doctor doctor) {
        return this.doctorRepository.save(doctor);
    }

    @Override
    public Result<Doctor, String> removeDoctor(String doctorId) {
        var optDoctor = this.doctorRepository.delete(doctorId);

        return optDoctor.isPresent()
                    ? Result.ok(optDoctor.get())
                    : Result.err("Failed to delete Doctor having id: " + doctorId);
    }

    @Override
    public Result<Doctor, String> updateDoctor(String doctorId, Doctor doctor) {
        var optDoctor = this.doctorRepository.update(doctorId, doctor);

        return optDoctor.isPresent()
                    ? Result.ok(optDoctor.get())
                    : Result.err("Failed to update Doctor having id: " + doctorId);
    }

    @Override
    public Result<Doctor, String> getDoctorById(String doctorId) {
        var optDoctor = this.doctorRepository.findById(doctorId);

        return optDoctor.isPresent()
                    ? Result.ok(optDoctor.get())
                    : Result.err("Doctor having id '" + doctorId + "' not found.");
    }

    @Override
    public MedicalRecord createMedicalRecord(Appointment appointment, String notes) {

        appointment.setAppointmentStatus(AppointmentStatus.COMPLETED);
        this.appointmentService.updateAppointment(appointment.getAppointmentId(), appointment);

        var medicalRecord = new MedicalRecord(
            notes,
            appointment.getDoctorId(),
            appointment.getPatientId(),
            appointment.getAppointmentTime()
        );

        this.medicalHistoryService.addMedicalRecord(medicalRecord);

        return medicalRecord;
    }

    @Override
    public List<Doctor> searchBy(String key) {
        List<Doctor> docs = new ArrayList<>();

        for(var doctor : this.doctorRepository.findAll()) {
            if(
                doctor.getName().contains(key) ||
                doctor.getPhoneNo().contains(key) ||
                doctor.getDoctorId().contains(key)
            ) {
                docs.add(doctor.copy());
            }
        }

        return docs;
    }
}
