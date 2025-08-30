package com.example.library.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {
    private Long id;
    private Long bookId;
    private String username;
    private LocalDateTime reservationDate;
    private String status;
    private LocalDateTime approvalDate;
}
