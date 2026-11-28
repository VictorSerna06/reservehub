package com.reservehub.api.repositories;

import com.reservehub.api.models.Day;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DayRepository extends JpaRepository<Day, Integer> {

    Optional<Day> findByDayName(String dayName);
}
