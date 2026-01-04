package org.example.Services.Billing;


import java.time.Duration;
import java.time.LocalTime;

import org.example.Entities.BillSummary;
import org.example.Entities.MedicalRecord;
import org.example.Entities.Patient;
import org.example.Repositories.Billing.IBillingRepository;
import org.example.Services.Doctor.IDoctorService;
import org.example.Services.Patient.IPatientService;
import org.example.Libs.Result.Result;

public class BillingService implements IBillingService {

    private IDoctorService doctorService;
    private IPatientService patientService;
    private IBillingRepository billingRepository;
    
    public BillingService(
        IDoctorService doctorService,
        IPatientService patientService,
        IBillingRepository billingRepository
    ) {
        this.doctorService = doctorService;
        this.patientService = patientService;
        this.billingRepository = billingRepository;
    }


    public Result<Double, String> calculateBill(MedicalRecord record) {
        var docResult = this.doctorService.getDoctorById(record.getDoctorId());

        if (docResult.isErr()) {
            return Result.err("Failed to calculate bill.");
        }

        double doctorFeePerHour = docResult.unwrap().getFee();

        LocalTime appointmentStartTime = record.getAppointmentTime();
        LocalTime appointmentEndTime = LocalTime.now();

        long minutes = Duration.between(appointmentStartTime, appointmentEndTime).toMinutes();
        double hours = minutes / 60.0;

        double total = hours * doctorFeePerHour;

        return Result.ok(total);
    }


    @Override
    public Result<BillSummary, String> pay(double cost, MedicalRecord record) {

        var patient = this.patientService.getPatientById(record.getPatientId());        
        var doctor = this.doctorService.getDoctorById(record.getDoctorId());

        if(patient.isErr() || doctor.isErr()) {
            return Result.err("Something went wrong while accepting payment.");
        }

        BillSummary billSummary = new BillSummary(
            "ss",
            cost,
            doctor.unwrap(),
            patient.unwrap()
        );

        return Result.ok(billSummary);
    }

    @Override
    public boolean hasPaid(MedicalRecord record) {        
        
        for(var bill : this.billingRepository.findAll()) {
        
            if(
                record.getDoctorId().equals(
                    bill.doctor().getDoctorId()
                )
            ) {
                return true;
            }
        }

        return false;
    }
 
    @Override
    public boolean hasPaid(Patient patient) {        
        
        for(var bill : this.billingRepository.findAll()) {
        
            if(
                patient.getPatientId().equals(
                    bill.patient().getPatientId()
                )
            ) {
                return true;
            }
        }

        return false;
    }
}
