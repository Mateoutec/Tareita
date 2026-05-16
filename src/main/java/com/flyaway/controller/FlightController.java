package com.flyaway.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.flyaway.dto.FlightBookRequestDTO;
import com.flyaway.dto.FlightResponseDTO;
import com.flyaway.dto.FlightSearchResponseDTO;
import com.flyaway.dto.NewFlightManyResponseDTO;
import com.flyaway.dto.NewFlightRequestDTO;
import com.flyaway.dto.NewIdDTO;
import com.flyaway.service.BookingService;
import com.flyaway.service.FlightService;
import com.flyaway.util.DateTimeUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService flightService;
    private final BookingService bookingService;

    public FlightController(FlightService flightService, BookingService bookingService) {
        this.flightService = flightService;
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<NewIdDTO> create(@Valid @RequestBody NewFlightRequestDTO newFlight) {
        return ResponseEntity.status(HttpStatus.CREATED).body(flightService.create(newFlight));
    }

    @PostMapping("/create-many")
    public ResponseEntity<NewFlightManyResponseDTO> createMany(@RequestBody JsonNode requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(flightService.createMany(requestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.findById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<FlightSearchResponseDTO> search(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) String estDepartureTimeFrom,
            @RequestParam(required = false) String estDepartureTimeTo,
            @RequestParam(required = false) String number,
            @RequestParam(required = false) String airline,
            @RequestParam(required = false) String departureFrom,
            @RequestParam(required = false) String departureTo,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to
    ) {
        String finalFlightNumber = firstNotBlank(flightNumber, number);
        String finalAirlineName = firstNotBlank(airlineName, airline);
        String rawFrom = firstNotBlank(estDepartureTimeFrom, firstNotBlank(departureFrom, from));
        String rawTo = firstNotBlank(estDepartureTimeTo, firstNotBlank(departureTo, to));
        Instant fromDate = DateTimeUtil.parseQuery(rawFrom, false);
        Instant toDate = DateTimeUtil.parseQuery(rawTo, true);
        return ResponseEntity.ok(flightService.search(finalFlightNumber, finalAirlineName, fromDate, toDate));
    }

    @PostMapping("/book")
    public ResponseEntity<NewIdDTO> book(@Valid @RequestBody FlightBookRequestDTO requestDTO,
                                         Authentication authentication) {
        return ResponseEntity.ok(bookingService.book(authentication.getName(), requestDTO));
    }

    private String firstNotBlank(String first, String second) {
        if (first != null && !first.isBlank()) {
            return first;
        }
        return second;
    }
}
