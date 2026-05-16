package com.flyaway.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.flyaway.model.Flight;

import java.time.Instant;

public class FlightResponseDTO {
    private String id;
    private String airlineName;
    private String flightNumber;
    private Instant estDepartureTime;
    private Instant estArrivalTime;
    private Integer availableSeats;
    private String origin;
    private String destination;

    public static FlightResponseDTO from(Flight flight) {
        FlightResponseDTO dto = new FlightResponseDTO();
        dto.id = String.valueOf(flight.getId());
        dto.airlineName = flight.getAirlineName();
        dto.flightNumber = flight.getFlightNumber();
        dto.estDepartureTime = flight.getEstDepartureTime();
        dto.estArrivalTime = flight.getEstArrivalTime();
        dto.availableSeats = flight.getAvailableSeats();
        dto.origin = flight.getOrigin();
        dto.destination = flight.getDestination();
        return dto;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public Instant getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(Instant estDepartureTime) { this.estDepartureTime = estDepartureTime; }
    public Instant getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(Instant estArrivalTime) { this.estArrivalTime = estArrivalTime; }

    @JsonProperty("departureTime")
    public Instant getDepartureTime() { return estDepartureTime; }

    @JsonProperty("arrivalTime")
    public Instant getArrivalTime() { return estArrivalTime; }

    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}
