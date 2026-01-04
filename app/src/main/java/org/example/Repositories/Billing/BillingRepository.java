package org.example.Repositories.Billing;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.example.Entities.BillSummary;

public class BillingRepository implements IBillingRepository {

    private Map<String, BillSummary> billingSummaries = new ConcurrentHashMap<>();

    @Override
    public BillSummary save(BillSummary entity) {
        var id = entity.billId();
        this.billingSummaries.put(id, entity);

        return entity;
    }

    @Override
    public Optional<BillSummary> delete(String key) {
        return Optional.ofNullable(
            this.billingSummaries.remove(key)
        );
    }

    @Override
    public Optional<BillSummary> update(String key, BillSummary entity) {
        return Optional.ofNullable(
            this.billingSummaries.computeIfPresent(key, (k, old) -> entity)
        );
    }

    @Override
    public Optional<BillSummary> findById(String key) {
        return Optional.ofNullable(
            this.billingSummaries.get(key)
        );
    }

    @Override
    public List<BillSummary> findAll() {
        return new ArrayList<>(this.billingSummaries.values());
    }

}
