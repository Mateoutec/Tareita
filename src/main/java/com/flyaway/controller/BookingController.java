package com.flyaway.controller;

import com.flyaway.dto.BookingResponseDTO;
import com.flyaway.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/flight/book/{id}")
    public ResponseEntity<BookingResponseDTO> findBookingByRequiredPath(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.findById(id));
    }

    @GetMapping("/flights/book/{id}")
    public ResponseEntity<BookingResponseDTO> findBookingByPluralPath(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.findById(id));
    }

    @GetMapping("/bookings/{id}")
    public ResponseEntity<BookingResponseDTO> findBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.findById(id));
    }
}
