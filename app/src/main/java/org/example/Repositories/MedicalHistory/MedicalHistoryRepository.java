package org.example.Repositories.MedicalHistory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.example.Entities.MedicalRecord;
import org.example.Libs.Utils;

public class MedicalHistoryRepository implements IMedicalHistoryRepository {

    private Map<String, MedicalRecord> medicalHistory = new ConcurrentHashMap<>();
    
    @Override
    public MedicalRecord save(MedicalRecord entity) {
        var id = entity.getRecordId();
        this.medicalHistory.put(id, entity);

        return entity.copy();
    }

    @Override
    public Optional<MedicalRecord> delete(String key) {
        return Optional.ofNullable(
            this.medicalHistory.get(key)
        );
    }

    @Override
    public Optional<MedicalRecord> update(String key, MedicalRecord entity) {
        if(!this.medicalHistory.containsKey(key)) {
            return Optional.empty();
        }

        var existingItem = this.medicalHistory.get(key);
        Utils.copyNonNullFields(entity, existingItem);

        return Optional.of(existingItem.copy());
    }

    @Override
    public Optional<MedicalRecord> findById(String key) {
        return Optional.ofNullable(
            this.medicalHistory.get(key).copy()
        );
    }

    @Override
    public List<MedicalRecord> findAll() {
        return new ArrayList<>(this.medicalHistory.values());
    }

}
