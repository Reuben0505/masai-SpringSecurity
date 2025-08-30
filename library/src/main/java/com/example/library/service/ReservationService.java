package com.example.library.service;

import com.example.library.model.Reservation;
import com.example.library.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public List<Reservation> getReservationsByUser(String username) {
        return reservationRepository.findByUsername(username);
    }

    public Reservation createReservation(Long bookId, String username) {
        Reservation reservation = new Reservation();
        reservation.setBookId(bookId);
        reservation.setUsername(username);
        reservation.setReservationDate(LocalDateTime.now());
        reservation.setStatus("PENDING");
        return reservationRepository.save(reservation);
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    public boolean approveReservation(Long id, boolean approved) {
        Optional<Reservation> reservationOpt = reservationRepository.findById(id);
        if (reservationOpt.isPresent()) {
            Reservation reservation = reservationOpt.get();
            reservation.setStatus(approved ? "APPROVED" : "REJECTED");
            reservation.setApprovalDate(LocalDateTime.now());
            reservationRepository.save(reservation);
            return true;
        }
        return false;
    }
}
