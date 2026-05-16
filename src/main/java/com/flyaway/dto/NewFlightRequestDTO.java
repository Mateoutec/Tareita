package com.flyaway.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.flyaway.util.FlexibleInstantDeserializer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public class NewFlightRequestDTO {
    @NotBlank
    private String airlineName;

    @NotBlank
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "flightNumber must match ^[A-Z]{2,3}[0-9]{3}$")
    private String flightNumber;

    @NotNull
    @JsonAlias({"departureTime", "departureDate", "departureDateTime", "departure_time", "departure", "fechaSalida"})
    @JsonDeserialize(using = FlexibleInstantDeserializer.class)
    private Instant estDepartureTime;

    @NotNull
    @JsonAlias({"arrivalTime", "arrivalDate", "arrivalDateTime", "arrival_time", "arrival", "fechaLlegada"})
    @JsonDeserialize(using = FlexibleInstantDeserializer.class)
    private Instant estArrivalTime;

    @NotNull
    @Positive
    @JsonAlias({"seats", "seatsAvailable", "available_seats", "asientosDisponibles"})
    private Integer availableSeats;

    @JsonAlias({"origin", "from", "origen"})
    private String origin;

    @JsonAlias({"destination", "to", "destino"})
    private String destination;

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public Instant getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(Instant estDepartureTime) { this.estDepartureTime = estDepartureTime; }
    public Instant getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(Instant estArrivalTime) { this.estArrivalTime = estArrivalTime; }
    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}
