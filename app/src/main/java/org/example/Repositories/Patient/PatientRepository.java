package org.example.Repositories.Patient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.example.Entities.Patient;
import org.example.Libs.Utils;

public class PatientRepository implements IPatientRepository {

    private Map<String, Patient> patients = new ConcurrentHashMap<>();

    @Override
    public Patient save(Patient entity) {
        var id = entity.getPatientId();

        this.patients.put(id, entity);

        return entity.copy();
    }

    @Override
    public Optional<Patient> delete(String key) {
        return Optional.ofNullable(
            this.patients.remove(key)
        );
    }

    @Override
    public Optional<Patient> update(String key, Patient entity) {
        if(!this.patients.containsKey(key)) {
            return Optional.empty();
        }
        
        var existingItem = this.patients.get(key);
        Utils.copyNonNullFields(entity, existingItem);

        return Optional.of(existingItem.copy());
    }

    @Override
    public Optional<Patient> findById(String key) {
        return Optional.ofNullable(
            this.patients.get(key).copy()
        );
    }

    @Override
    public List<Patient> findAll() {
        return new ArrayList<>(this.patients.values());
    }

}
