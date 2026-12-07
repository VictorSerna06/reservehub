package com.reservehub.api.repositories;

import com.reservehub.api.models.CatalogService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CatalogServiceRepository extends JpaRepository<CatalogService, Integer> {

    Optional<CatalogService> findByName(String name);

    List<CatalogService> findByState_StateName(String stateName);
}