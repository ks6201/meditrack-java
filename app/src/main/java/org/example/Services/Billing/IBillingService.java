package org.example.Services.Billing;

import org.example.Libs.Payable;
import org.example.Entities.MedicalRecord;
import org.example.Entities.Patient;

public interface IBillingService extends Payable {
    boolean hasPaid(Patient patient);
    boolean hasPaid(MedicalRecord record);
}
