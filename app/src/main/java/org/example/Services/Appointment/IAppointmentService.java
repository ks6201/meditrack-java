package org.example.Services.Appointment;

import java.util.List;

import org.example.Entities.Appointment;
import org.example.Libs.Searchable;
import org.example.Libs.Result.Result;

public interface IAppointmentService extends Searchable<String, Appointment> {
    Appointment bookAppointment(Appointment appointment);
    Result<Appointment, String> cancelAppointment(String appointmentId);
    Result<Appointment, String> updateAppointment(String appointmentId, Appointment appointment);
    Result<Appointment, String> getaAppointmentById(String appointmentId);
    List<Appointment> getAllAppointments();
    boolean markAppointComplete(String appointmentId);
}
