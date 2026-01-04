package org.example.Libs;

import org.example.Entities.BillSummary;
import org.example.Entities.MedicalRecord;
import org.example.Libs.Result.Result;

public interface Payable {
    Result<BillSummary, String> pay(double cost, MedicalRecord record);
}
