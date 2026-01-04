package org.example.Repositories.Appointment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.example.Entities.Appointment;
import org.example.Libs.Utils;

public class AppointmentRepository implements IAppointmentRepository {

    private Map<String, Appointment> appointments = new ConcurrentHashMap<>();

    @Override
    public Appointment save(Appointment entity) {
        var id = entity.getAppointmentId();
        this.appointments.put(id, entity);

        return entity.copy();
    }

    @Override
    public Optional<Appointment> delete(String key) {
        return Optional.ofNullable(
            this.appointments.remove(key)
        );
    }

    @Override
    public Optional<Appointment> update(String key, Appointment entity) {
        if(!this.appointments.containsKey(key)) {
            return Optional.empty();
        }

        var existingItem = this.appointments.get(key);

        Utils.copyNonNullFields(entity, existingItem);

        return Optional.of(existingItem.copy());
    }

    @Override
    public Optional<Appointment> findById(String key) {
        return Optional.ofNullable(
            this.appointments.get(key).copy()  
        );
    }


    @Override
    public List<Appointment> findAll() {
        return new ArrayList<>(this.appointments.values());
    }
}
