package com.flyaway.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotNull;

public class FlightBookRequestDTO {
    @NotNull
    @JsonAlias({"id", "flight_id", "idFlight", "idVuelo"})
    private Long flightId;

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }
}
