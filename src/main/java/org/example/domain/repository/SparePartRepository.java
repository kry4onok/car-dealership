package org.example.domain.repository;

import org.example.domain.entities.SparePart;
import org.example.domain.valueobjects.SparePartId;

import java.util.List;
import java.util.Optional;

public interface SparePartRepository {

    Optional<SparePart> findById(SparePartId id);

    List<SparePart> findAll();

    void save(SparePart sparePart);

    void deleteById(SparePartId id);

    boolean existsById(SparePartId id);
}