package com.tripfactory.visaCaseService.repository.impl;

import com.tripfactory.visaCaseService.model.VisaCases;
import com.tripfactory.visaCaseService.repository.VisaCaseRepository;

import jakarta.persistence.EntityManager;

public class VisaCaseRepositoryImpl implements VisaCaseRepository {

    private EntityManager entityManager;

    public VisaCaseRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    @Override
    public VisaCases save(VisaCases visaCase) {
        try {
            entityManager.persist(visaCase);
            return visaCase;
        } catch (Exception e) {
            throw new RuntimeException("Error saving visa case: " + e.getMessage());
        }
    }
}
