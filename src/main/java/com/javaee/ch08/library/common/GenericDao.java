package com.javaee.ch08.library.common;

import java.util.ArrayList;
import java.util.List;

public class GenericDao<T extends BaseEntity> {
    private final List<T> entities = new ArrayList<>();
    private Long currentId = 1L;

    public synchronized void addEntity(T entity) {
        entity.setId(currentId++);
        entities.add(entity);
    }

    public boolean deleteEntityById(Long id) {
        return entities.removeIf(entity -> id.equals(entity.getId()));
    }

    public T getEntityById(Long id) {
        for (T entity : entities) {
            if (id.equals(entity.getId())) {
                return entity;
            }
        }
        return null;
    }

    public List<T> getAllEntities() {
        return new ArrayList<>(entities);
    }

    public boolean updateEntity(T updatedEntity) {
        Long id = updatedEntity.getId();
        for (int i = 0; i < entities.size(); i++) {
            T entity = entities.get(i);
            if (id.equals(entity.getId())) {
                entities.set(i, updatedEntity);
                return true;
            }
        }
        return false;
    }
}
