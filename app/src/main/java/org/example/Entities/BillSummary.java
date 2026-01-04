package org.example.Entities;

import java.text.DecimalFormat;

public record BillSummary(
    String billId,
    double totalAmount,
    Doctor doctor,
    Patient patient
) {
    public BillSummary {
        doctor = doctor.copy();
        patient = patient.copy();
    }

    @Override
    public String toString() {
        var df = new DecimalFormat("#.##");
        var repr = "BillSummary {";

        repr += "\n    Doctor: " + doctor.getName();
        repr += "\n    Patient: " + patient.getName();
        repr += "\n    Doctor Specialization: " + doctor.getSpecialization();
        repr += "\n    Total Amount: " + df.format(totalAmount);
        repr += "\n}";

        return repr;
    }
}
