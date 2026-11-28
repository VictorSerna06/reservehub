package com.reservehub.api.repositories;

import com.reservehub.api.models.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StateRepository extends JpaRepository<State, Integer> {

    Optional<State> findByStateName(String stateName);
}