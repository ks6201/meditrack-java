package org.example.Repositories;

import java.util.List;
import java.util.Optional;

public interface ICrudRepository<Entity, PrimaryKey> {
    Entity save(Entity entity);
    Optional<Entity> delete(PrimaryKey key);
    Optional<Entity> update(PrimaryKey key, Entity entity);
    Optional<Entity> findById(PrimaryKey key);
    List<Entity> findAll();
}
