package org.example;

import java.time.LocalTime;

import org.example.Entities.Appointment;
import org.example.Entities.AppointmentStatus;
import org.example.Entities.Doctor;
import org.example.Entities.Patient;
import org.example.Entities.Specialization;
import org.example.Repositories.Appointment.AppointmentRepository;
import org.example.Repositories.Billing.BillingRepository;
import org.example.Repositories.Doctor.DoctorRepository;
import org.example.Repositories.MedicalHistory.MedicalHistoryRepository;
import org.example.Repositories.Patient.PatientRepository;
import org.example.Services.Appointment.AppointmentService;
import org.example.Services.Billing.BillingService;
import org.example.Services.Doctor.DoctorService;
import org.example.Services.MedicalHistory.MedicalHistoryService;
import org.example.Services.Patient.PatientService;

public class App {

    public static void main(String[] args) {

        var patient = new Patient(
            "John Doe", 
            41, 
            "Male",  
            "0987654321"
        );

        var doctor = new Doctor(
            "Dr. Rick", 
            43, 
            20, 
            "Male", 
            "0123456789",
            Specialization.SURGEON
        );


        var appointmentRepo = new AppointmentRepository();
        var appointmentSvc = new AppointmentService(appointmentRepo);

        var appointment = appointmentSvc.bookAppointment(new Appointment(
            doctor.getDoctorId(),
            patient.getPatientId(),
            LocalTime.of(12, 14),
            AppointmentStatus.PENDING
        ));

        var patientRepo = new PatientRepository();
        var patientSvc = new PatientService(patientRepo);

        var medicalHistoryRepo = new MedicalHistoryRepository();
        var medicalHistoryService = new MedicalHistoryService(medicalHistoryRepo);

        var doctorRepo = new DoctorRepository();
        var doctorSvc = new DoctorService(doctorRepo, appointmentSvc, medicalHistoryService);

        patientSvc.addPatient(patient);
        doctorSvc.addDoctor(doctor);

        // After the health checkup.
        var medRecord = doctorSvc.createMedicalRecord(
            appointment,
            "Doctor notes about patient after checkup"
        );

        var billingRepo = new BillingRepository();
        var billingSvc = new BillingService(doctorSvc, patientSvc, billingRepo);

        var cost = billingSvc.calculateBill(medRecord);

        var billingSummary = billingSvc.pay(cost.unwrap(), medRecord);

        System.out.println(billingSummary.unwrap());
    }
}
