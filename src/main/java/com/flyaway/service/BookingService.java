package com.flyaway.service;

import com.flyaway.dto.BookingResponseDTO;
import com.flyaway.dto.FlightBookRequestDTO;
import com.flyaway.dto.NewIdDTO;
import com.flyaway.event.BookingCreatedEvent;
import com.flyaway.exception.ApiException;
import com.flyaway.model.Booking;
import com.flyaway.model.Customer;
import com.flyaway.model.Flight;
import com.flyaway.repository.BookingRepository;
import com.flyaway.repository.FlightRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserService userService;
    private final ApplicationEventPublisher publisher;

    public BookingService(BookingRepository bookingRepository,
                          FlightRepository flightRepository,
                          UserService userService,
                          ApplicationEventPublisher publisher) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userService = userService;
        this.publisher = publisher;
    }

    @Transactional
    public NewIdDTO book(String customerEmail, FlightBookRequestDTO dto) {
        Customer customer = userService.getByEmail(customerEmail);
        Flight flight = flightRepository.findById(dto.getFlightId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Flight not found"));

        if (flight.getAvailableSeats() <= 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Flight is full");
        }

        Instant now = Instant.now().truncatedTo(ChronoUnit.MICROS);

        if (!now.isBefore(flight.getEstDepartureTime())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Cannot book a past or in-transit flight");
        }

        if (hasScheduleConflict(customer, flight)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Customer already has an overlapping flight");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Booking booking = bookingRepository.save(new Booking(customer, flight, now));
        publisher.publishEvent(new BookingCreatedEvent(booking));

        return new NewIdDTO(booking.getId());
    }

    public BookingResponseDTO findById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Booking not found"));

        return BookingResponseDTO.from(booking);
    }

    private boolean hasScheduleConflict(Customer customer, Flight newFlight) {
        List<Booking> currentBookings = bookingRepository.findByCustomer(customer);

        for (Booking booking : currentBookings) {
            Flight existing = booking.getFlight();

            boolean overlap = newFlight.getEstDepartureTime().isBefore(existing.getEstArrivalTime())
                    && newFlight.getEstArrivalTime().isAfter(existing.getEstDepartureTime());

            if (overlap) {
                return true;
            }
        }

        return false;
    }
}