package org.example.Services.Appointment;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.example.Entities.Appointment;
import org.example.Entities.AppointmentStatus;
import org.example.Entities.Doctor;
import org.example.Libs.Result.Result;
import org.example.Repositories.Appointment.IAppointmentRepository;
import org.example.Services.Doctor.IDoctorService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AppointmentService implements IAppointmentService {

    private IDoctorService doctorService;
    private IAppointmentRepository appointmentRepository;

    public AppointmentService(IAppointmentRepository repo) {
        this.appointmentRepository = repo;
    }

    @Override
    public Appointment bookAppointment(Appointment appointment) {
        return this.appointmentRepository.save(appointment);
    }

    @Override
    public Result<Appointment, String> cancelAppointment(String appointmentId) {
        var app = new Appointment();
        app.setAppointmentStatus(AppointmentStatus.CANCELLED);

        return this.updateAppointment(appointmentId, app);
    }

    @Override
    public Result<Appointment, String> updateAppointment(String appointmentId, Appointment appointment) {
        var optAppointment = this.appointmentRepository.update(appointmentId, appointment);

        return optAppointment.isPresent()
                    ? Result.ok(optAppointment.get())
                    : Result.err("Failed to update Appointment having id: " + appointmentId);
    }
    
    @Override
    public Result<Appointment, String> getaAppointmentById(String appointmentId) {
        var optAppointment = this.appointmentRepository.findById(appointmentId);

        return optAppointment.isPresent()
                    ? Result.ok(optAppointment.get())
                    : Result.err("Appointment having id '" + appointmentId + "' not found.");
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return this.appointmentRepository.findAll();
    }

    @Override
    public boolean markAppointComplete(String appointmentId) {
        var app = new Appointment();
        app.setAppointmentStatus(AppointmentStatus.COMPLETED);

        var optAppointment = this.updateAppointment(appointmentId, app);

        return optAppointment.isErr() ? false : true;
    }


    @Override
    public List<Appointment> searchBy(String key) {
        List<Appointment> appointments = new ArrayList<>(); 

        Set<String> doctorIds =
            doctorService.searchBy(key).stream()
                .map(Doctor::getDoctorId)
                .collect(Collectors.toSet());

        for(var appointment : this.appointmentRepository.findAll()) {
            if(
                doctorIds.contains(appointment.getDoctorId()) ||
                appointment.getAppointmentTime().toString().contains(key) || // can be improved.
                appointment.getAppointmentId().contains(key)       
            ) {
                appointments.add(appointment.copy());
            }
        }

        return appointments;
    }

}
