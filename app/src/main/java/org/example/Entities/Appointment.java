package org.example.Entities;

import java.time.LocalTime;

import org.example.Libs.Copyable;
import org.example.Libs.IDGen.AppointmentIDGenerator;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Appointment implements Copyable<Appointment> {
    private String doctorId;
    private String patientId;
    private String appointmentId = AppointmentIDGenerator.generate();
    private LocalTime appointmentTime;
    private AppointmentStatus appointmentStatus;



    public Appointment(String doctorId, String patientId, LocalTime appointmentTime, AppointmentStatus appointmentStatus) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.appointmentTime = appointmentTime;
        this.appointmentStatus = appointmentStatus;
    }

    public Appointment(Appointment other) {
        this.doctorId = other.doctorId;
        this.patientId = other.patientId;
        this.appointmentId = other.appointmentId;
        this.appointmentTime = other.appointmentTime;
        this.appointmentStatus = other.appointmentStatus;
    }

    @Override
    public Appointment copy() {
        return new Appointment(this);
    }
}
