package com.flyaway.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.flyaway.dto.FlightResponseDTO;
import com.flyaway.dto.FlightSearchResponseDTO;
import com.flyaway.dto.NewFlightManyResponseDTO;
import com.flyaway.dto.NewFlightRequestDTO;
import com.flyaway.dto.NewIdDTO;
import com.flyaway.exception.ApiException;
import com.flyaway.model.Flight;
import com.flyaway.repository.FlightRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class FlightService {
    private final FlightRepository flightRepository;
    private final ObjectMapper objectMapper;
    private final Validator validator;

    public FlightService(FlightRepository flightRepository, ObjectMapper objectMapper, Validator validator) {
        this.flightRepository = flightRepository;
        this.objectMapper = objectMapper;
        this.validator = validator;
    }

    @Transactional
    public NewIdDTO create(NewFlightRequestDTO dto) {
        Flight saved = createEntity(dto);
        return new NewIdDTO(saved.getId());
    }

    @Transactional
    public NewFlightManyResponseDTO createMany(JsonNode request) {
        List<NewFlightRequestDTO> flights = extractFlights(request);
        List<String> ids = new ArrayList<>();
        for (NewFlightRequestDTO dto : flights) {
            ids.add(String.valueOf(createEntity(dto).getId()));
        }
        return new NewFlightManyResponseDTO(ids);
    }

    public FlightResponseDTO findById(Long id) {
        return FlightResponseDTO.from(getById(id));
    }

    public Flight getById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Flight not found"));
    }

    public FlightSearchResponseDTO search(String flightNumber, String airlineName, Instant from, Instant to) {
        String number = norm(flightNumber);
        String airline = norm(airlineName);
        List<FlightResponseDTO> flights = flightRepository.findAll().stream()
                .filter(f -> number.isBlank() || f.getFlightNumber().toLowerCase().contains(number))
                .filter(f -> airline.isBlank() || f.getAirlineName().toLowerCase().contains(airline))
                .filter(f -> from == null || !f.getEstDepartureTime().isBefore(from))
                .filter(f -> to == null || !f.getEstDepartureTime().isAfter(to))
                .map(FlightResponseDTO::from)
                .toList();
        return new FlightSearchResponseDTO(flights);
    }

    private Flight createEntity(NewFlightRequestDTO dto) {
        validateBean(dto);
        if (!dto.getEstDepartureTime().isBefore(dto.getEstArrivalTime())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Estimated departure time must be before estimated arrival time");
        }
        String flightNumber = dto.getFlightNumber().trim().toUpperCase();
        if (flightRepository.existsByFlightNumber(flightNumber)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Flight number already exists");
        }
        Flight flight = new Flight(
                dto.getAirlineName().trim(),
                flightNumber,
                dto.getEstDepartureTime(),
                dto.getEstArrivalTime(),
                dto.getAvailableSeats(),
                blankToNull(dto.getOrigin()),
                blankToNull(dto.getDestination())
        );
        return flightRepository.save(flight);
    }

    private void validateBean(NewFlightRequestDTO dto) {
        Set<ConstraintViolation<NewFlightRequestDTO>> violations = validator.validate(dto);
        if (!violations.isEmpty()) {
            String message = violations.iterator().next().getPropertyPath() + ": " + violations.iterator().next().getMessage();
            throw new ApiException(HttpStatus.BAD_REQUEST, message);
        }
    }

    private List<NewFlightRequestDTO> extractFlights(JsonNode request) {
        if (request == null || request.isNull()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        JsonNode list = null;
        if (request.isArray()) {
            list = request;
        } else {
            for (String field : List.of("inputs", "flights", "items", "data", "requests", "list", "flightList", "newFlights", "newFlightList")) {
                if (request.has(field) && request.get(field).isArray()) {
                    list = request.get(field);
                    break;
                }
            }
        }

        List<NewFlightRequestDTO> result = new ArrayList<>();
        if (list != null) {
            for (JsonNode node : list) {
                result.add(objectMapper.convertValue(node, NewFlightRequestDTO.class));
            }
        } else if (request.isObject() && request.has("flightNumber")) {
            result.add(objectMapper.convertValue(request, NewFlightRequestDTO.class));
        } else {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Expected an array or an object with flights/items/data");
        }

        if (result.isEmpty()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "At least one flight is required");
        }
        return result;
    }

    private String norm(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
