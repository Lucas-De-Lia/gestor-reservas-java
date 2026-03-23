package com.lucas.delia.dev.reservation.service;

import com.lucas.delia.dev.reservation.exception.BusinessRuleException;
import com.lucas.delia.dev.reservation.exception.ReservationNotFoundException;
import com.lucas.delia.dev.reservation.model.entity.Reservation;
import com.lucas.delia.dev.reservation.model.entity.ReservationStatus;
import com.lucas.delia.dev.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {
    private final ReservationRepository reservationRepository;

    public ReservaService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Transactional(readOnly = true)
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Transactional
    public Reservation createReservation(Reservation reservation) {
        boolean exists = reservationRepository.existsByDateAndTime(reservation.getDate(), reservation.getTime());

        if (exists) {
            throw new BusinessRuleException("A reservation already exists for the selected date and time.");
        }

        reservation.setStatus(ReservationStatus.ACTIVE);
        return reservationRepository.save(reservation);
    }

    @Transactional
    public Reservation cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException("Reservation with id " + id + " was not found."));

        if (reservation.getStatus() == ReservationStatus.CANCELED) {
            throw new BusinessRuleException("Reservation with id " + id + " is already canceled.");
        }

        reservation.setStatus(ReservationStatus.CANCELED);
        return reservationRepository.save(reservation);
    }
}
