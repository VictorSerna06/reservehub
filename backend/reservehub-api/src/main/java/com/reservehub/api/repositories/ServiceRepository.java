package com.reservehub.api.repositories;

import com.reservehub.api.models.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ServiceRepository extends JpaRepository<Service, Integer> {

    Optional<Service> findByName(String name);

    List<Service> findByState_StateName(String stateName);
}