package org.example.Repositories.Doctor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.example.Entities.Doctor;
import org.example.Libs.Utils;

public class DoctorRepository implements IDoctorRepository {

    private Map<String, Doctor> doctors = new ConcurrentHashMap<>(); 

    @Override
    public Doctor save(Doctor entity) {
        String id = entity.getDoctorId();
        this.doctors.put(id, entity);

        return entity.copy();
    }

    @Override
    public Optional<Doctor> delete(String key) {

        return Optional.ofNullable(
            this.doctors.remove(key)
        );
    }

    @Override
    public Optional<Doctor> update(String key, Doctor entity) {
        if(!this.doctors.containsKey(key)) {
            return Optional.empty();
        }
        
        var existingItem = this.doctors.get(key);

        Utils.copyNonNullFields(entity, existingItem);

        return Optional.of(existingItem.copy());
    }

    @Override
    public Optional<Doctor> findById(String key) {
        return Optional.ofNullable(
            this.doctors.get(key).copy()
        );
    }

    @Override
    public List<Doctor> findAll() {
        return new ArrayList<>(
            this.doctors.values()
        );
    }

}
