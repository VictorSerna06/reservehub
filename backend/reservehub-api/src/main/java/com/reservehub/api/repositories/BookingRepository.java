package com.reservehub.api.repositories;

import com.reservehub.api.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByServiceName(String serviceName);

    List<Booking> findByUserId(Integer userId);

    List<Booking> findByServiceId(Integer serviceId);

    List<Booking> findByBookingDate(LocalDate date);

    List<Booking> findByStatus_StatusName(String statusName);
}