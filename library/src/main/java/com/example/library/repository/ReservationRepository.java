package com.example.library.repository;

import com.example.library.model.Reservation;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ReservationRepository {
    private final Map<Long, Reservation> reservations = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ReservationRepository() {
        save(new Reservation(null, 1L, "student", LocalDateTime.now().minusDays(1), "PENDING", null));
        save(new Reservation(null, 2L, "student", LocalDateTime.now().minusHours(5), "APPROVED", LocalDateTime.now().minusHours(2)));
    }

    public List<Reservation> findAll() {
        return new ArrayList<>(reservations.values());
    }

    public Optional<Reservation> findById(Long id) {
        return Optional.ofNullable(reservations.get(id));
    }

    public Reservation save(Reservation reservation) {
        if (reservation.getId() == null) {
            reservation.setId(idGenerator.getAndIncrement());
        }
        reservations.put(reservation.getId(), reservation);
        return reservation;
    }

    public List<Reservation> findByUsername(String username) {
        return reservations.values().stream()
                .filter(r -> r.getUsername().equals(username))
                .toList();
    }

    public List<Reservation> findByStatus(String status) {
        return reservations.values().stream()
                .filter(r -> r.getStatus().equals(status))
                .toList();
    }
}
