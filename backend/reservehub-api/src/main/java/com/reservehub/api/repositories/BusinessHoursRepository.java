package com.reservehub.api.repositories;

import com.reservehub.api.models.BusinessHours;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BusinessHoursRepository extends JpaRepository<BusinessHours, Integer> {

    List<BusinessHours> findByDay_DayName(String dayName);
}