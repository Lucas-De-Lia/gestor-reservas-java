package com.lucas.delia.dev.reservation.repository;

import com.lucas.delia.dev.reservation.model.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    boolean existsByDateAndTime(LocalDate date, LocalTime time);

}
